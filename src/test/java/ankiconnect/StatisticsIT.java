package ankiconnect;

import ankiconnect.notes.request.Create;
import ankiconnect.scheduling.request.Answer;
import ankiconnect.scheduling.request.Predict;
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
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
class StatisticsIT {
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
    void readsCollectionSummary() {
        var summary = ankiClient.statistics().getStatisticsSummary();
        assertThat(summary.cardCount()).isNotNegative();
        assertThat(summary.noteCount()).isNotNegative();
        assertThat(summary.reviewCount()).isNotNegative();
        assertThat(summary.reviewTimeMs()).isNotNegative();
    }

    @Test
    void summaryCountsCreatedCardAndReview() {
        ankiClient.decks().createDeck("IT-Deck-Stats");
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, "IT-Deck-Stats"),
                Map.of("Front", "stats-front", "Back", "stats-back")));
        var cardId = created.cardIds().get(0);

        var before = ankiClient.statistics().getStatisticsSummary(
                new Reference(null, "IT-Deck-Stats"));
        assertThat(before.cardCount()).isEqualTo(1);
        assertThat(before.newCount()).isEqualTo(1);

        var token = ankiClient.scheduling().predictAnswers(Predict.of(cardId)).stateToken();
        ankiClient.scheduling().answerCard(Answer.of(cardId, Rating.GOOD, token));

        var after = ankiClient.statistics().getStatisticsSummary(
                new Reference(null, "IT-Deck-Stats"));
        assertThat(after.reviewCount()).isEqualTo(1);
        assertThat(after.learningCount()).isEqualTo(1);
    }

    @Test
    void readsTodayStatistics() {
        var today = ankiClient.statistics().getTodayStatistics();
        assertThat(today.day()).isEqualTo(LocalDate.now());
        assertThat(today.count()).isNotNegative();
        assertThat(today.nextDayAt()).isNotNull();
    }

    @Test
    void reviewDaysIncludeAnsweredCard() {
        ankiClient.decks().createDeck("IT-Deck-ReviewDays");
        var created = ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "Basic"),
                new Reference(null, "IT-Deck-ReviewDays"),
                Map.of("Front", "days-front", "Back", "days-back")));
        var cardId = created.cardIds().get(0);
        var token = ankiClient.scheduling().predictAnswers(Predict.of(cardId)).stateToken();
        ankiClient.scheduling().answerCard(Answer.of(cardId, Rating.GOOD, token));

        var days = ankiClient.statistics().getReviewDays();
        assertThat(days).isNotEmpty();
        assertThat(days.get(0).day()).isEqualTo(LocalDate.now());
        assertThat(days.get(0).count()).isPositive();
    }

    @Test
    void readsStatisticsHtml() {
        var html = ankiClient.statistics().getStatisticsHtml();
        assertThat(html.html()).isNotBlank();
        assertThat(html.format()).isEqualTo("legacyReport");
    }
}