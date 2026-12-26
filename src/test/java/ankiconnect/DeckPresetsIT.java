package ankiconnect;

import ankiconnect.deckPresets.request.Assign;
import ankiconnect.deckPresets.request.Create;
import ankiconnect.deckPresets.request.Delete;
import ankiconnect.deckPresets.request.Get;
import ankiconnect.shared.Deck;
import ankiconnect.shared.EntitySummary;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@Testcontainers
class DeckPresetsIT {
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
    void deleteTestPresetsAndDecks() {
        for (Deck deck : ankiClient.decks().listDecks()) {
            if (deck.name().startsWith("IT-Deck")) {
                ankiClient.decks().deleteDecks(List.of(new Reference(null, deck.name())));
            }
        }
        for (EntitySummary preset : ankiClient.deckPresets().listDeckPresets()) {
            if (preset.name().startsWith("IT-Preset")) {
                // An in-use preset needs a replacement; unused ones ignore it
                ankiClient.operations().waitForOperation(ankiClient.deckPresets().deleteDeckPreset(
                                Delete.of(new Reference(null, preset.name()), new Reference(null, "Default"))),
                        Duration.ofMinutes(2));
            }
        }
    }

    private String createITPreset(String name) {
        return ankiClient.deckPresets().createDeckPreset(
                        Create.of(name, new Reference(null, "Default"))).id().id();
    }

    @Test
    void listsPresetsIncludingDefault() {
        assertThat(ankiClient.deckPresets().listDeckPresets())
                .extracting(EntitySummary::name)
                .contains("Default");
    }

    @Test
    void createsAndGetsPreset() {
        var created = ankiClient.deckPresets().createDeckPreset(
                Create.of("IT-Preset-CRUD", new Reference(null, "Default")));
        assertThat(created.id()).isNotNull();
        assertThat(created.name()).isEqualTo("IT-Preset-CRUD");
        assertThat(created.settings()).isNotNull();
        assertThat(created.modifiedAt()).isNotNull();

        var byName = ankiClient.deckPresets().getDeckPreset(new Reference(null, "IT-Preset-CRUD"));
        assertThat(byName.id()).isEqualTo(created.id());
    }

    @Test
    void assignsPresetToDeck() {
        ankiClient.decks().createDeck("IT-Deck-Assign");
        var presetId = createITPreset("IT-Preset-Assign");

        var operation = ankiClient.operations().waitForOperation(
                ankiClient.deckPresets().assignDeckPreset(Assign.of(
                        List.of(new Reference(null, "IT-Deck-Assign")),
                        new Reference(null, "IT-Preset-Assign"))),
                Duration.ofMinutes(2));
        assertThat(operation.isSucceeded()).isTrue();
        var items = operation.result().get("items");
        assertThat(items.size()).isEqualTo(1);
        assertThat(items.get(0).get("result").get("changed").asBoolean()).isTrue();

        var deck = ankiClient.decks().getDeck(new Reference(null, "IT-Deck-Assign"));
        assertThat(deck.presetId().id()).isEqualTo(presetId);
    }

    @Test
    void deletesInUsePresetWithReplacement() {
        ankiClient.decks().createDeck("IT-Deck-Delete");
        createITPreset("IT-Preset-Delete");
        ankiClient.operations().waitForOperation(ankiClient.deckPresets().assignDeckPreset(
                Assign.of(List.of(new Reference(null, "IT-Deck-Delete")),
                        new Reference(null, "IT-Preset-Delete"))), Duration.ofMinutes(2));

        var operation = ankiClient.operations().waitForOperation(
                ankiClient.deckPresets().deleteDeckPreset(
                        Delete.of(new Reference(null, "IT-Preset-Delete"), new Reference(null, "Default"))),
                Duration.ofMinutes(2));
        assertThat(operation.isSucceeded()).isTrue();
        assertThat(operation.result().get("changed").asBoolean()).isTrue();

        // The deck fell back to the Default preset
        var defaultId = ankiClient.deckPresets().getDeckPreset(new Reference(null, "Default")).id().id();
        assertThat(ankiClient.decks().getDeck(new Reference(null, "IT-Deck-Delete")).presetId().id())
                .isEqualTo(defaultId);
        assertThat(ankiClient.deckPresets().listDeckPresets())
                .extracting(EntitySummary::name)
                .doesNotContain("IT-Preset-Delete");
    }

    @Test
    void rejectsDeletingInUsePresetWithoutReplacement() {
        ankiClient.decks().createDeck("IT-Deck-InUse");
        createITPreset("IT-Preset-InUse");
        ankiClient.operations().waitForOperation(ankiClient.deckPresets().assignDeckPreset(
                Assign.of(List.of(new Reference(null, "IT-Deck-InUse")),
                        new Reference(null, "IT-Preset-InUse"))), Duration.ofMinutes(2));

        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.operations().waitForOperation(
                        ankiClient.deckPresets().deleteDeckPreset(
                                Delete.of(new Reference(null, "IT-Preset-InUse"))),
                        Duration.ofMinutes(2)))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1008));
    }

    @Test
    void rejectsDeletingDefaultPreset() {
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.operations().waitForOperation(
                        ankiClient.deckPresets().deleteDeckPreset(
                                Delete.of(new Reference(null, "Default"))),
                        Duration.ofMinutes(2)))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1008));
    }
}