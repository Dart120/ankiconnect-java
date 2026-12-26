package ankiconnect;

import ankiconnect.notes.request.Create;
import ankiconnect.packages.request.Export;
import ankiconnect.packages.request.Import;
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

import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@Testcontainers
class PackagesIT {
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
    void deleteTestDecks() {
        for (var deck : ankiClient.decks().listDecks()) {
            if (deck.name().startsWith("IT-Deck")) {
                ankiClient.decks().deleteDecks(List.of(new Reference(null, deck.name())));
            }
        }
    }

    @Test
    void exportsAndImportsPackage() {
        ankiClient.decks().createDeck("IT-Deck-Export");
        ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, "IT-Deck-Export"),
                Map.of("Front", "package-front", "Back", "package-back")));

        var export = ankiClient.operations().waitForOperation(
                ankiClient.packages().exportPackage(
                        Export.of(new Reference(null, "IT-Deck-Export"), "/tmp/it-package.apkg")),
                Duration.ofMinutes(2));
        assertThat(export.isSucceeded()).isTrue();
        assertThat(export.result().get("path").asText()).isEqualTo("/tmp/it-package.apkg");

        var importResult = ankiClient.operations().waitForOperation(
                ankiClient.packages().importPackage(Import.of("/tmp/it-package.apkg")),
                Duration.ofMinutes(2));
        assertThat(importResult.isSucceeded()).isTrue();
        assertThat(importResult.result().get("completed").asBoolean()).isTrue();
    }

    @Test
    void exportUnknownDeckFails() {
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.operations().waitForOperation(
                        ankiClient.packages().exportPackage(
                                Export.of(new Reference(null, "IT-Deck-Ghost"), "/tmp/it-ghost.apkg")),
                        Duration.ofMinutes(2)))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1001));
    }

    @Test
    void importMissingPackageFails() {
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.operations().waitForOperation(
                        ankiClient.packages().importPackage(Import.of("/tmp/it-missing.apkg")),
                        Duration.ofMinutes(2)))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1001));
    }
}