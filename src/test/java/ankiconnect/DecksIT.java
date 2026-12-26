package ankiconnect;

import ankiconnect.decks.request.Update;
import ankiconnect.notes.request.Create;
import ankiconnect.shared.Deck;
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
class DecksIT {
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
        for (Deck deck : ankiClient.decks().listDecks()) {
            if (deck.name().startsWith("IT-Deck")) {
                ankiClient.decks().deleteDecks(List.of(new Reference(null, deck.name())));
            }
        }
    }

    @Test
    void createsAndGetDeck() {
        var created = ankiClient.decks().createDeck("IT-Deck-CRUD");
        assertThat(created.id()).isNotNull();
        assertThat(created.name()).isEqualTo("IT-Deck-CRUD");

        var byName = ankiClient.decks().getDeck(new Reference(null, "IT-Deck-CRUD"));
        assertThat(byName.id()).isEqualTo(created.id());

        // Creating an exact existing name returns the existing deck
        var again = ankiClient.decks().createDeck("IT-Deck-CRUD");
        assertThat(again.id()).isEqualTo(created.id());
    }

    @Test
    void listsDecks() {
        ankiClient.decks().createDeck("IT-Deck-List");
        assertThat(ankiClient.decks().listDecks())
                .extracting(Deck::name)
                .contains("Default", "IT-Deck-List");
    }

    @Test
    void getsDeckCounts() {
        var deck = ankiClient.decks().createDeck("IT-Deck-Counts");
        var counts = ankiClient.decks().getDeckCounts(new Reference(null, "IT-Deck-Counts"));
        assertThat(counts.deckId()).isEqualTo(deck.id());
        assertThat(counts.newCount()).isZero();
        assertThat(counts.learning()).isZero();
        assertThat(counts.review()).isZero();
        assertThat(counts.total()).isZero();
    }

    @Test
    void updatesDeck() {
        var deck = ankiClient.decks().createDeck("IT-Deck-Old");
        var renamed = ankiClient.decks().updateDeck(Update.of(new Reference(null, "IT-Deck-Old"), "IT-Deck-New"));
        assertThat(renamed.id()).isEqualTo(deck.id());
        assertThat(renamed.name()).isEqualTo("IT-Deck-New");
        assertThat(ankiClient.decks().getDeck(new Reference(null, "IT-Deck-New")).id()).isEqualTo(deck.id());
    }

    @Test
    void deletesDecks() {
        ankiClient.decks().createDeck("IT-Deck-Del");
        ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, "IT-Deck-Del"),
                Map.of("Front", "doomed", "Back", "doomed")));

        var items = ankiClient.decks().deleteDecks(List.of(new Reference(null, "IT-Deck-Del")));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();
        assertThat(items.get(0).result().changed()).isTrue();

        assertThatExceptionOfType(AnkiConnectException.class)
                .isThrownBy(() -> ankiClient.decks().getDeck(new Reference(null, "IT-Deck-Del")));
    }

    @Test
    void deleteReportsItemErrorForUnknownDeck() {
        var items = ankiClient.decks().deleteDecks(List.of(new Reference("999999999", null)));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isTrue();
        assertThat(items.get(0).error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
        });
    }

    @Test
    void cancelsTerminalOperation() {
        var handle = ankiClient.collection().checkIntegrity();
        var operation = ankiClient.operations().waitForOperation(handle, Duration.ofMinutes(5));
        assertThat(operation.isSucceeded()).isTrue();

        // Already terminal operations report requested=false instead of failing
        var result = ankiClient.operations().cancelOperation(handle.operationId());
        assertThat(result.requested()).isFalse();
    }

    @Test
    void cancelUnknownOperationThrows() {
        assertThatExceptionOfType(AnkiConnectException.class)
                .isThrownBy(() -> ankiClient.operations().cancelOperation("does-not-exist"))
                .satisfies(e -> assertThat(e.apiError()).isNotNull().satisfies(error -> {
                    assertThat(error.code()).isEqualTo(1001);
                }));
    }
}