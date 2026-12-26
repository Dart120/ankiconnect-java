package ankiconnect;

import ankiconnect.cards.request.Get;
import ankiconnect.cards.request.GetMany;
import ankiconnect.cards.request.Move;
import ankiconnect.cards.request.Render;
import ankiconnect.cards.request.SetFlags;
import ankiconnect.cards.request.SetSuspended;
import ankiconnect.notes.request.Create;
import ankiconnect.shared.CardQueue;
import ankiconnect.shared.Deck;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.Reference;
import ankiconnect.shared.SchedulingType;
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
class CardsIT {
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

    private EntityId createCardIn(String deckName, String front, String back) {
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, deckName),
                Map.of("Front", front, "Back", back)));
        assertThat(created.cardIds()).hasSize(1);
        return created.cardIds().get(0);
    }

    @Test
    void getCardReturnsStoredState() {
        ankiClient.decks().createDeck("IT-Deck-CardGet");
        var cardId = createCardIn("IT-Deck-CardGet", "get-front", "get-back");

        var card = ankiClient.cards().getCard(Get.of(cardId));
        assertThat(card.id()).isEqualTo(cardId);
        assertThat(card.deck().name()).isEqualTo("IT-Deck-CardGet");
        assertThat(card.templateIndex()).isZero();
        assertThat(card.flags()).isZero();
        assertThat(card.modifiedAt()).isNotNull();
        assertThat(card.scheduling().type()).isEqualTo(SchedulingType.NEW);
        assertThat(card.scheduling().queue()).isEqualTo(CardQueue.NEW);
    }

    @Test
    void getCardsManyReturnsItemsInInputOrder() {
        ankiClient.decks().createDeck("IT-Deck-CardGetMany");
        var first = createCardIn("IT-Deck-CardGetMany", "many-1", "back-1");
        var second = createCardIn("IT-Deck-CardGetMany", "many-2", "back-2");

        var items = ankiClient.cards().getCardsMany(GetMany.of(List.of(first, second)));
        assertThat(items).hasSize(2);
        assertThat(items).allSatisfy(item -> assertThat(item.isError()).isFalse());
        assertThat(items.get(0).result().id()).isEqualTo(first);
        assertThat(items.get(1).result().id()).isEqualTo(second);

        // An unknown id yields a per-item error instead of failing the batch
        var withUnknown = ankiClient.cards().getCardsMany(
                GetMany.of(List.of(first, new EntityId("999999999"))));
        assertThat(withUnknown.get(0).isError()).isFalse();
        assertThat(withUnknown.get(1).isError()).isTrue();
        assertThat(withUnknown.get(1).error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
        });
    }

    @Test
    void renderCardRendersQuestionAndAnswer() {
        ankiClient.decks().createDeck("IT-Deck-CardRender");
        var cardId = createCardIn("IT-Deck-CardRender", "render-front", "render-back");

        var rendered = ankiClient.cards().renderCard(Render.of(cardId));
        assertThat(rendered.cardId()).isEqualTo(cardId);
        assertThat(rendered.questionHtml()).contains("render-front");
        assertThat(rendered.answerHtml()).contains("render-back");
        assertThat(rendered.css()).isNotNull();
    }

    @Test
    void searchCardsFindsCreatedCards() {
        ankiClient.decks().createDeck("IT-Deck-CardSearch");
        var cardId = createCardIn("IT-Deck-CardSearch", "search-front", "search-back");

        var page = ankiClient.cards().searchCards("deck:IT-Deck-CardSearch");
        assertThat(page.ids()).contains(cardId);
    }

    @Test
    void moveCardsMovesToTargetDeck() {
        ankiClient.decks().createDeck("IT-Deck-CardMoveFrom");
        ankiClient.decks().createDeck("IT-Deck-CardMoveTo");
        var cardId = createCardIn("IT-Deck-CardMoveFrom", "move-front", "move-back");

        var items = ankiClient.cards().moveCards(
                Move.of(List.of(cardId), new Reference(null, "IT-Deck-CardMoveTo")));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();
        assertThat(items.get(0).result().changed()).isTrue();

        assertThat(ankiClient.cards().getCard(cardId).deck().name()).isEqualTo("IT-Deck-CardMoveTo");
    }

    @Test
    void setCardFlagsUpdatesFlag() {
        ankiClient.decks().createDeck("IT-Deck-CardFlags");
        var cardId = createCardIn("IT-Deck-CardFlags", "flag-front", "flag-back");

        var items = ankiClient.cards().setCardFlags(SetFlags.of(List.of(cardId), 3));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();
        assertThat(items.get(0).result().changed()).isTrue();
        assertThat(ankiClient.cards().getCard(cardId).flags()).isEqualTo(3);

        // Clearing the flag again is allowed (0 means "no flag")
        ankiClient.cards().setCardFlags(List.of(cardId), 0);
        assertThat(ankiClient.cards().getCard(cardId).flags()).isZero();
    }

    @Test
    void setCardsSuspendedSuspendsAndRestores() {
        ankiClient.decks().createDeck("IT-Deck-CardSuspend");
        var cardId = createCardIn("IT-Deck-CardSuspend", "suspend-front", "suspend-back");

        var suspended = ankiClient.cards().setCardsSuspended(SetSuspended.of(List.of(cardId), true));
        assertThat(suspended).hasSize(1);
        assertThat(suspended.get(0).isError()).isFalse();
        assertThat(ankiClient.cards().getCard(cardId).scheduling().queue()).isEqualTo(CardQueue.SUSPENDED);

        // Suspending twice is idempotent
        var again = ankiClient.cards().setCardsSuspended(List.of(cardId), true);
        assertThat(again.get(0).isError()).isFalse();

        var restored = ankiClient.cards().setCardsSuspended(List.of(cardId), false);
        assertThat(restored.get(0).isError()).isFalse();
        assertThat(ankiClient.cards().getCard(cardId).scheduling().queue()).isEqualTo(CardQueue.NEW);
    }

    @Test
    void getUnknownCardThrowsNotFound() {
        assertThatExceptionOfType(AnkiConnectException.class)
                .isThrownBy(() -> ankiClient.cards().getCard(new EntityId("999999999")))
                .satisfies(e -> assertThat(e.apiError()).isNotNull().satisfies(error -> {
                    assertThat(error.code()).isEqualTo(1001);
                }));
    }
}