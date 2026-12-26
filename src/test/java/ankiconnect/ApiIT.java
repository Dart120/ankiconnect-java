package ankiconnect;

import ankiconnect.access.response.PermissionStatus;
import ankiconnect.api.request.Command;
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

@Testcontainers
class ApiIT {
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

    @Test
    void describesApi() {
        var description = ankiClient.api().describe();
        assertThat(description).isNotNull().satisfies(d -> {
            assertThat(d.apiMajor()).isEqualTo(1);
            assertThat(d.ankiVersion()).isNotBlank();
            assertThat(d.schema()).isNotNull();
            assertThat(d.methods()).isNotEmpty();
            assertThat(d.methods()).anySatisfy(m -> {
                assertThat(m.name()).isEqualTo("notes.get");
                assertThat(m.available()).isTrue();
            });
            assertThat(d.limits()).isNotNull().satisfies(l -> {
                assertThat(l.maxPageSize()).isPositive();
                assertThat(l.maxBatchItems()).isPositive();
            });
        });
    }

    @Test
    void executesCommandsSequentially() {
        var handle = ankiClient.api().execute(List.of(
                Command.of("decks.list"),
                Command.of("notes.search", Map.of("query", "deck:Default"))));
        assertThat(handle.operationId()).isNotBlank();
        assertThat(handle.method()).isEqualTo("api.execute");

        var operation = ankiClient.operations().waitForOperation(handle, Duration.ofMinutes(2));
        assertThat(operation.isSucceeded()).isTrue();
        var items = operation.result().get("items");
        assertThat(items.isArray()).isTrue();
        assertThat(items.size()).isEqualTo(2);
        assertThat(items.get(0).get("index").asInt()).isZero();
        assertThat(items.get(0).get("method").asText()).isEqualTo("decks.list");
        assertThat(items.get(0).get("result").isArray()).isTrue();
        assertThat(items.get(1).get("index").asInt()).isEqualTo(1);
        assertThat(items.get(1).get("method").asText()).isEqualTo("notes.search");
        assertThat(items.get(1).get("result").has("ids")).isTrue();
    }

    @Test
    void continuesAfterCommandErrors() {
        var handle = ankiClient.api().execute(List.of(
                Command.of("notes.get", Map.of("id", "999999999"))));

        // The batch itself succeeds; the failed command is reported per item
        var operation = ankiClient.operations().waitForOperation(handle, Duration.ofMinutes(2));
        assertThat(operation.isSucceeded()).isTrue();
        var item = operation.result().get("items").get(0);
        assertThat(item.has("error")).isTrue();
        assertThat(item.get("error").get("code").asInt()).isEqualTo(1001);
        assertThat(item.has("result")).isFalse();
    }

    @Test
    void requestsPermission() {
        var permission = ankiClient.access().requestPermission();
        assertThat(permission).isNotNull();
        assertThat(permission.permission()).isIn(PermissionStatus.GRANTED, PermissionStatus.DENIED);
    }
}