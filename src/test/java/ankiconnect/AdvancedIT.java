package ankiconnect;

import ankiconnect.advanced.request.ImportReviews;
import ankiconnect.advanced.request.RawCardPatch;
import ankiconnect.advanced.request.ReviewImport;
import ankiconnect.advanced.request.UpdateCardScheduling;
import ankiconnect.notes.request.Create;
import ankiconnect.reviews.response.ReviewFactor;
import ankiconnect.reviews.response.ReviewFactorEncoding;
import ankiconnect.reviews.response.ReviewKind;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.Interval;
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
class AdvancedIT {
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

    private EntityId createCard(String deckName) {
        ankiClient.decks().createDeck(deckName);
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, deckName),
                Map.of("Front", "advanced-front", "Back", "advanced-back")));
        return created.cardIds().get(0);
    }

    @Test
    void updatesCardSchedulingRawFields() {
        var cardId = createCard("IT-Deck-Advanced");
        var updated = ankiClient.advanced().updateCardScheduling(UpdateCardScheduling.of(
                cardId, new RawCardPatch(5, null, null, null, null, null, null)));
        assertThat(updated.id()).isEqualTo(cardId);
        assertThat(updated.scheduling().intervalDays()).isEqualTo(5);

        var withCustomData = ankiClient.advanced().updateCardScheduling(UpdateCardScheduling.of(
                cardId, new RawCardPatch(null, null, null, null, null, null, "{\"x\":1}")));
        assertThat(withCustomData.scheduling().intervalDays()).isEqualTo(5);
    }

    @Test
    void updateUnknownCardFails() {
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.advanced().updateCardScheduling(UpdateCardScheduling.of(
                        new EntityId("999999999999"),
                        new RawCardPatch(5, null, null, null, null, null, null))))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1001));
    }

    @Test
    void importsReviewHistory() {
        var cardId = createCard("IT-Deck-Reviews");
        var review = new ReviewImport(new EntityId("999999991"), cardId, Rating.GOOD,
                new Interval(4, IntervalUnit.DAYS), new Interval(1, IntervalUnit.DAYS),
                new ReviewFactor(ReviewFactorEncoding.LEGACY_SM2_EASE_PERMILLE, 2500),
                5000, ReviewKind.REVIEW);
        var imported = ankiClient.operations().waitForOperation(
                ankiClient.advanced().importReviews(ImportReviews.of(List.of(review))),
                Duration.ofMinutes(2));
        assertThat(imported.isSucceeded()).isTrue();
        assertThat(imported.result().get("changedCount").asInt()).isEqualTo(1);
    }

    @Test
    void importDuplicateReviewIdFails() {
        var cardId = createCard("IT-Deck-DupReviews");
        var review = new ReviewImport(new EntityId("999999992"), cardId, Rating.GOOD,
                new Interval(4, IntervalUnit.DAYS), new Interval(1, IntervalUnit.DAYS),
                new ReviewFactor(ReviewFactorEncoding.LEGACY_SM2_EASE_PERMILLE, 2500),
                5000, ReviewKind.REVIEW);
        ankiClient.operations().waitForOperation(
                ankiClient.advanced().importReviews(ImportReviews.of(List.of(review))),
                Duration.ofMinutes(2));

        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.operations().waitForOperation(
                        ankiClient.advanced().importReviews(ImportReviews.of(List.of(review))),
                        Duration.ofMinutes(2)))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1008));
    }

    @Test
    void importReviewForUnknownCardFails() {
        var review = new ReviewImport(new EntityId("999999993"), new EntityId("999999999999"),
                Rating.GOOD, new Interval(4, IntervalUnit.DAYS), new Interval(1, IntervalUnit.DAYS),
                new ReviewFactor(ReviewFactorEncoding.LEGACY_SM2_EASE_PERMILLE, 2500),
                5000, ReviewKind.REVIEW);
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.operations().waitForOperation(
                        ankiClient.advanced().importReviews(ImportReviews.of(List.of(review))),
                        Duration.ofMinutes(2)))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1001));
    }
}