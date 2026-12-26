package ankiconnect;

import ankiconnect.notes.request.Create;
import ankiconnect.shared.Reference;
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
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@Testcontainers
class CollectionIT {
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

    // collection.sync is not covered: it requires configured Anki sync credentials, which the
    // API docs say need a disposable account and separate integration testing.

    @Test
    void getsCollection() {
        var collection = ankiClient.collection().getCollection();
        assertThat(collection).isNotNull().satisfies(c -> {
            assertThat(c.profile()).isNotBlank();
            assertThat(c.session()).isNotNull();
            assertThat(c.scheduler()).isNotNull();
        });
    }

    @Test
    void refreshesCollection() {
        var ack = ankiClient.collection().refreshCollection();
        assertThat(ack).isNotNull();
    }

    @Test
    void checksIntegrity() {
        var handle = ankiClient.collection().checkIntegrity();
        assertThat(handle.operationId()).isNotBlank();
        assertThat(handle.method()).isEqualTo("collection.checkIntegrity");

        var operation = ankiClient.operations().waitForOperation(handle, Duration.ofMinutes(5));
        assertThat(operation.isSucceeded()).isTrue();
        assertThat(operation.result().has("problems")).isTrue();
        assertThat(operation.result().get("problems").isArray()).isTrue();
    }

    @Test
    void undoesCollectionChange() {
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, "Default"),
                Map.of("Front", "undo-me", "Back", "undo-me")));

        var handle = ankiClient.collection().undoCollection();
        assertThat(handle.operationId()).isNotBlank();
        assertThat(handle.method()).isEqualTo("collection.undo");

        var operation = ankiClient.operations().waitForOperation(handle, Duration.ofMinutes(2));
        assertThat(operation.isSucceeded()).isTrue();

        // The undone note creation is gone
        assertThatExceptionOfType(AnkiConnectException.class)
                .isThrownBy(() -> ankiClient.notes().getNote(created.noteId()));
    }
}