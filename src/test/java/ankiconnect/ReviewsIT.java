package ankiconnect;

import ankiconnect.notes.request.Create;
import ankiconnect.reviews.request.GetLatestId;
import ankiconnect.reviews.request.ListReviews;
import ankiconnect.reviews.request.Membership;
import ankiconnect.reviews.response.ReviewKind;
import ankiconnect.scheduling.request.Answer;
import ankiconnect.scheduling.request.Predict;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.IntervalUnit;
import ankiconnect.shared.Rating;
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
class ReviewsIT {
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

    private EntityId createAnsweredCard(String deckName, String front, String back, Rating rating) {
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, deckName),
                Map.of("Front", front, "Back", back)));
        var cardId = created.cardIds().get(0);
        var token = ankiClient.scheduling().predictAnswers(Predict.of(cardId)).stateToken();
        ankiClient.scheduling().answerCard(Answer.of(cardId, rating, token));
        return cardId;
    }

    @Test
    void listsReviewsOfCards() {
        ankiClient.decks().createDeck("IT-Deck-ReviewsList");
        var cardId = createAnsweredCard("IT-Deck-ReviewsList", "review-front", "review-back", Rating.GOOD);

        var page = ankiClient.reviews().listReviews(ListReviews.ofCards(List.of(cardId)));
        assertThat(page.items()).hasSize(1);
        assertThat(page.nextCursor()).isNull();
        var review = page.items().get(0);
        assertThat(review.cardId()).isEqualTo(cardId);
        assertThat(review.rating()).isEqualTo(Rating.GOOD);
        assertThat(review.kind()).isEqualTo(ReviewKind.LEARNING);
        assertThat(review.interval().unit()).isEqualTo(IntervalUnit.SECONDS);
        assertThat(review.answeredAt()).isNotNull();
        assertThat(review.factor()).isNotNull();
        assertThat(review.syncSequence()).isEqualTo(-1);
    }

    @Test
    void listsReviewsOfDeck() {
        ankiClient.decks().createDeck("IT-Deck-ReviewsDeck");
        var cardId = createAnsweredCard("IT-Deck-ReviewsDeck", "deck-front", "deck-back", Rating.EASY);

        var page = ankiClient.reviews().listReviews(
                ListReviews.ofDeck(new Reference(null, "IT-Deck-ReviewsDeck")));
        assertThat(page.items()).extracting(review -> review.cardId()).contains(cardId);
    }

    @Test
    void pagesReviewsWithCursor() {
        ankiClient.decks().createDeck("IT-Deck-ReviewsPaging");
        var first = createAnsweredCard("IT-Deck-ReviewsPaging", "page-1", "back-1", Rating.GOOD);
        var second = createAnsweredCard("IT-Deck-ReviewsPaging", "page-2", "back-2", Rating.GOOD);

        var pageOne = ankiClient.reviews().listReviews(
                ListReviews.ofDeck(new Reference(null, "IT-Deck-ReviewsPaging")).withLimit(1));
        assertThat(pageOne.items()).hasSize(1);
        assertThat(pageOne.nextCursor()).isNotBlank();

        var pageTwo = ankiClient.reviews().listReviews(
                ListReviews.ofDeck(new Reference(null, "IT-Deck-ReviewsPaging"))
                        .withLimit(1).withCursor(pageOne.nextCursor()));
        assertThat(pageTwo.items()).hasSize(1);
        assertThat(pageTwo.items().get(0).cardId()).isIn(first, second);
        assertThat(pageTwo.items().get(0).id()).isNotEqualTo(pageOne.items().get(0).id());
    }

    @Test
    void readsLatestReviewId() {
        ankiClient.decks().createDeck("IT-Deck-LatestId");
        var cardId = createAnsweredCard("IT-Deck-LatestId", "latest-front", "latest-back", Rating.GOOD);

        var latest = ankiClient.reviews().getLatestReviewId(
                GetLatestId.ofCards(List.of(cardId)));
        assertThat(latest.id()).isNotNull();

        var page = ankiClient.reviews().listReviews(ListReviews.ofCards(List.of(cardId)));
        assertThat(latest.id()).isEqualTo(page.items().get(0).id());
    }

    @Test
    void latestReviewIdIsNullWithoutReviews() {
        ankiClient.decks().createDeck("IT-Deck-NoReviews");
        var latest = ankiClient.reviews().getLatestReviewId(
                GetLatestId.ofDeck(new Reference(null, "IT-Deck-NoReviews")));
        assertThat(latest.id()).isNull();
    }

    @Test
    void membershipSelectsCurrentOrHomeDeck() {
        ankiClient.decks().createDeck("IT-Deck-Membership");
        var cardId = createAnsweredCard("IT-Deck-Membership", "member-front", "member-back", Rating.GOOD);

        var current = ankiClient.reviews().listReviews(
                ListReviews.ofCards(List.of(cardId)).withMembership(Membership.CURRENT));
        assertThat(current.items()).hasSize(1);
    }

    @Test
    void rejectsEmptyLimit() {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ListReviews.of().withLimit(0));
    }
}