package ankiconnect;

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

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
class ProfilesIT {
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
    void listsProfiles() {
        var profiles = ankiClient.profiles().listProfiles();
        assertThat(profiles).isNotEmpty();
        assertThat(profiles).allSatisfy(profile -> assertThat(profile.name()).isNotBlank());
    }

    @Test
    void getsActiveProfile() {
        var profile = ankiClient.profiles().getActiveProfile();
        assertThat(profile).isNotNull();
        assertThat(profile.name()).isNotBlank();
        assertThat(ankiClient.profiles().listProfiles()).contains(profile);
    }

    @Test
    void switchesToActiveProfile() {
        var active = ankiClient.profiles().getActiveProfile();
        var handle = ankiClient.profiles().switchProfile(active.name());
        assertThat(handle.operationId()).isNotBlank();
        assertThat(handle.method()).isEqualTo("profiles.switch");

        var operation = ankiClient.operations().waitForOperation(handle, Duration.ofMinutes(2));
        assertThat(operation.isSucceeded()).isTrue();
        assertThat(operation.result().get("profile").asText()).isEqualTo(active.name());
        assertThat(operation.result().get("session").asText()).isNotBlank();
        assertThat(operation.result().get("scheduler").asText()).isIn("sm2", "fsrs");
    }
}