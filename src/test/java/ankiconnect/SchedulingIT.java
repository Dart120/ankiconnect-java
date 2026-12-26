package ankiconnect;

import ankiconnect.notes.request.Create;
import ankiconnect.scheduling.request.Answer;
import ankiconnect.scheduling.request.AnswerMany;
import ankiconnect.scheduling.request.Get;
import ankiconnect.scheduling.request.GetDue;
import ankiconnect.scheduling.request.GetQueue;
import ankiconnect.scheduling.request.Predict;
import ankiconnect.scheduling.request.RepositionNewCards;
import ankiconnect.scheduling.request.Reset;
import ankiconnect.scheduling.request.SetDueDates;
import ankiconnect.shared.DueKind;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.IntervalUnit;
import ankiconnect.shared.Rating;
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
class SchedulingIT {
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

    private EntityId createCardIn(String deckName, String front, String back) {
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, deckName),
                Map.of("Front", front, "Back", back)));
        assertThat(created.cardIds()).hasSize(1);
        return created.cardIds().get(0);
    }

    private String stateTokenFor(EntityId cardId) {
        return ankiClient.scheduling().predictAnswers(Predict.of(cardId)).stateToken();
    }

    @Test
    void predictsAnswersForNewCard() {
        ankiClient.decks().createDeck("IT-Deck-Predict");
        var cardId = createCardIn("IT-Deck-Predict", "predict-front", "predict-back");

        var predictions = ankiClient.scheduling().predictAnswers(cardId);
        assertThat(predictions.cardId()).isEqualTo(cardId);
        assertThat(predictions.source()).isEqualTo("scheduler");
        assertThat(predictions.stateToken()).isNotBlank();
        assertThat(predictions.answers()).extracting(answer -> answer.rating().name())
                .containsExactly("AGAIN", "HARD", "GOOD", "EASY");
        assertThat(predictions.answers().get(0).label()).isNotBlank();
        assertThat(predictions.answers().get(0).interval().unit()).isEqualTo(IntervalUnit.SECONDS);
        assertThat(predictions.answers().get(3).interval().unit()).isEqualTo(IntervalUnit.DAYS);
    }

    @Test
    void answersCardAndUpdatesScheduling() {
        ankiClient.decks().createDeck("IT-Deck-Answer");
        var cardId = createCardIn("IT-Deck-Answer", "answer-front", "answer-back");

        var result = ankiClient.scheduling().answerCard(
                Answer.of(cardId, Rating.GOOD, stateTokenFor(cardId)));
        assertThat(result.cardId()).isEqualTo(cardId);
        assertThat(result.reviewId()).isNotNull();
        assertThat(result.scheduling().type()).isEqualTo(SchedulingType.LEARNING);
        assertThat(result.scheduling().learningIntervalSeconds()).isNotNull();

        var state = ankiClient.scheduling().getScheduling(cardId);
        assertThat(state.type()).isEqualTo(SchedulingType.LEARNING);
        assertThat(state.repetitions()).isEqualTo(1);
    }

    @Test
    void rejectsStaleStateToken() {
        ankiClient.decks().createDeck("IT-Deck-Stale");
        var cardId = createCardIn("IT-Deck-Stale", "stale-front", "stale-back");
        var token = stateTokenFor(cardId);

        ankiClient.scheduling().answerCard(Answer.of(cardId, Rating.GOOD, token));
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.scheduling().answerCard(Answer.of(cardId, Rating.GOOD, token)))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1008));
    }

    @Test
    void answersManyInOneRequest() {
        ankiClient.decks().createDeck("IT-Deck-AnswerMany");
        var first = createCardIn("IT-Deck-AnswerMany", "many-1", "back-1");
        var second = createCardIn("IT-Deck-AnswerMany", "many-2", "back-2");

        var items = ankiClient.scheduling().answerCardsMany(AnswerMany.of(List.of(
                Answer.of(first, Rating.GOOD, stateTokenFor(first)),
                Answer.of(second, Rating.EASY, stateTokenFor(second)))));
        assertThat(items).hasSize(2);
        assertThat(items).allSatisfy(item -> {
            assertThat(item.isError()).isFalse();
            assertThat(item.result().reviewId()).isNotNull();
        });
        assertThat(items.get(0).result().cardId()).isEqualTo(first);
        assertThat(items.get(1).result().cardId()).isEqualTo(second);
    }

    @Test
    void readsDueInfo() {
        ankiClient.decks().createDeck("IT-Deck-Due");
        var cardId = createCardIn("IT-Deck-Due", "due-front", "due-back");

        var info = ankiClient.scheduling().getDueInfo(GetDue.of(cardId));
        assertThat(info.cardId()).isEqualTo(cardId);
        assertThat(info.available()).isTrue();
    }

    @Test
    void resetsCards() {
        ankiClient.decks().createDeck("IT-Deck-Reset");
        var cardId = createCardIn("IT-Deck-Reset", "reset-front", "reset-back");

        var items = ankiClient.scheduling().resetCards(Reset.of(List.of(cardId)));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();
        assertThat(items.get(0).result().changed()).isTrue();

        // An unknown id yields a per-item error instead of failing the batch
        var withUnknown = ankiClient.scheduling().resetCards(
                Reset.of(List.of(new EntityId("999999999"))));
        assertThat(withUnknown.get(0).isError()).isTrue();
        assertThat(withUnknown.get(0).error().code()).isEqualTo(1001);
    }

    @Test
    void setsDueDates() {
        ankiClient.decks().createDeck("IT-Deck-DueDate");
        var cardId = createCardIn("IT-Deck-DueDate", "duedate-front", "duedate-back");

        var items = ankiClient.scheduling().setDueDates(SetDueDates.of(List.of(cardId), "1"));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();

        var state = ankiClient.scheduling().getScheduling(cardId);
        assertThat(state.due().kind()).isEqualTo(DueKind.DAY);
    }

    @Test
    void repositionsNewCards() {
        ankiClient.decks().createDeck("IT-Deck-Reposition");
        var first = createCardIn("IT-Deck-Reposition", "reposition-1", "back-1");
        var second = createCardIn("IT-Deck-Reposition", "reposition-2", "back-2");

        var count = ankiClient.scheduling().repositionNewCards(
                RepositionNewCards.of(List.of(first, second), 5));
        assertThat(count.changedCount()).isEqualTo(2);

        assertThat(ankiClient.scheduling().getScheduling(first).due().position()).isEqualTo(5);
        assertThat(ankiClient.scheduling().getScheduling(second).due().position()).isEqualTo(6);
    }

    @Test
    void readsQueueOfSelectedDeck() {
        // The headless container has the Default deck selected; a card created there shows up
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, "Default"),
                Map.of("Front", "queue-front", "Back", "queue-back")));
        try {
            var queue = ankiClient.scheduling().getQueue(GetQueue.of(10));
            assertThat(queue.cards()).extracting(queued -> queued.cardId())
                    .contains(created.cardIds().get(0));
            assertThat(queue.newCount()).isPositive();
        } finally {
            ankiClient.notes().deleteNotes(List.of(created.noteId()));
        }
    }
}