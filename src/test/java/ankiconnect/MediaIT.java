package ankiconnect;

import ankiconnect.media.request.Collision;
import ankiconnect.media.request.Delete;
import ankiconnect.media.request.Get;
import ankiconnect.media.request.HashAlgorithm;
import ankiconnect.media.request.ListMedia;
import ankiconnect.media.request.MediaSource;
import ankiconnect.media.request.SkipIfHash;
import ankiconnect.media.request.Store;
import ankiconnect.shared.Reference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.images.builder.ImageFromDockerfile;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.Base64;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@Testcontainers
class MediaIT {
    @Container
    static GenericContainer<?> anki = ankiContainer()
            .withExposedPorts(8765)
            .waitingFor(Wait.forHttp("/").forStatusCode(200))
            .withStartupTimeout(Duration.ofMinutes(10));

    private static GenericContainer<?> ankiContainer() {
        String prebuiltImage = System.getProperty("ankiconnect.test.image");
        if (prebuiltImage != null) {
            return new GenericContainer<>(DockerImageName.parse(prebuiltImage));
        }
        return new GenericContainer<>(new ImageFromDockerfile("ankiconnect-java-test", false)
                .withDockerfile(Path.of("./Dockerfile")));
    }

    static AnkiConnect ankiClient;

    @BeforeAll
    static void setUp() {
        ankiClient = new AnkiConnect(anki.getHost(), anki.getMappedPort(8765));
        TestSupport.awaitCollectionReady(ankiClient);
    }

    @AfterEach
    void deleteTestMedia() {
        for (var deck : ankiClient.decks().listDecks()) {
            if (deck.name().startsWith("IT-Deck")) {
                ankiClient.decks().deleteDecks(List.of(new Reference(null, deck.name())));
            }
        }
        for (String filename : ankiClient.media().listMedia(ListMedia.of("it-media*"))) {
            try {
                ankiClient.media().deleteMedia(filename);
            } catch (AnkiConnectException ignored) {
                // Already gone
            }
        }
    }

    private static String base64Of(String content) {
        return Base64.getEncoder().encodeToString(content.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void storesListsReadsAndDeletesMedia() {
        var content = "it-media round-trip content";
        var stored = ankiClient.operations().waitForOperation(
                ankiClient.media().storeMedia(Store.of("it-media-roundtrip.txt",
                        MediaSource.fromBase64(base64Of(content)))),
                Duration.ofMinutes(2));
        assertThat(stored.isSucceeded()).isTrue();
        assertThat(stored.result().get("filename").asText()).isEqualTo("it-media-roundtrip.txt");
        assertThat(stored.result().get("status").asText()).isEqualTo("stored");
        assertThat(stored.result().get("sha256").asText()).hasSize(64);

        assertThat(ankiClient.media().listMedia(ListMedia.of("it-media*")))
                .contains("it-media-roundtrip.txt");

        var fetched = ankiClient.media().getMedia(Get.of("it-media-roundtrip.txt"));
        assertThat(fetched.filename()).isEqualTo("it-media-roundtrip.txt");
        assertThat(new String(Base64.getDecoder().decode(fetched.data()), StandardCharsets.UTF_8))
                .isEqualTo(content);

        var deleted = ankiClient.media().deleteMedia(Delete.of("it-media-roundtrip.txt"));
        assertThat(deleted.changed()).isTrue();
        assertThat(ankiClient.media().listMedia(ListMedia.of("it-media*")))
                .doesNotContain("it-media-roundtrip.txt");
    }

    @Test
    void rejectsDeletingUnknownMedia() {
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(
                () -> ankiClient.media().deleteMedia("it-media-does-not-exist.txt"))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1001));
    }

    @Test
    void renamesOnCollisionByDefault() {
        var first = base64Of("it-media collision one");
        var second = base64Of("it-media collision two");
        ankiClient.operations().waitForOperation(ankiClient.media().storeMedia(
                Store.of("it-media-collision.txt", MediaSource.fromBase64(first))), Duration.ofMinutes(2));
        var renamed = ankiClient.operations().waitForOperation(ankiClient.media().storeMedia(
                Store.of("it-media-collision.txt", MediaSource.fromBase64(second))), Duration.ofMinutes(2));

        assertThat(renamed.isSucceeded()).isTrue();
        assertThat(renamed.result().get("filename").asText())
                .startsWith("it-media-collision-")
                .endsWith(".txt");
        assertThat(renamed.result().get("status").asText()).isEqualTo("stored");
    }

    @Test
    void replacesOnExplicitCollision() {
        var first = base64Of("it-media replace one");
        var second = base64Of("it-media replace two");
        ankiClient.operations().waitForOperation(ankiClient.media().storeMedia(
                Store.of("it-media-replace.txt", MediaSource.fromBase64(first))), Duration.ofMinutes(2));
        var replaced = ankiClient.operations().waitForOperation(ankiClient.media().storeMedia(
                Store.of("it-media-replace.txt", MediaSource.fromBase64(second))
                        .withCollision(Collision.REPLACE)), Duration.ofMinutes(2));

        assertThat(replaced.result().get("filename").asText()).isEqualTo("it-media-replace.txt");
        var fetched = ankiClient.media().getMedia("it-media-replace.txt");
        assertThat(new String(Base64.getDecoder().decode(fetched.data()), StandardCharsets.UTF_8))
                .isEqualTo("it-media replace two");
    }

    @Test
    void skipsWhenHashMatches() throws Exception {
        var content = "it-media skip content";
        var data = base64Of(content);
        ankiClient.operations().waitForOperation(ankiClient.media().storeMedia(
                Store.of("it-media-skip.txt", MediaSource.fromBase64(data))), Duration.ofMinutes(2));

        // MD5 of the same bytes matches, so the store is skipped
        var digest = java.util.HexFormat.of().formatHex(
                MessageDigest.getInstance("MD5").digest(content.getBytes(StandardCharsets.UTF_8)));
        var result = ankiClient.operations().waitForOperation(ankiClient.media().storeMedia(
                Store.of("it-media-skip.txt", MediaSource.fromBase64(data))
                        .withSkipIfHash(new SkipIfHash(HashAlgorithm.MD5, digest))),
                Duration.ofMinutes(2));

        assertThat(result.isSucceeded()).isTrue();
        assertThat(result.result().get("filename").isNull()).isTrue();
        assertThat(result.result().get("status").asText()).isEqualTo("skipped");
    }

    @Test
    void readsMediaDirectory() {
        var directory = ankiClient.media().getMediaDirectory();
        assertThat(directory.path()).isNotBlank();
    }
}