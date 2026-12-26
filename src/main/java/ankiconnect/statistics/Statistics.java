package ankiconnect.statistics;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.statistics.request.GetHtml;
import ankiconnect.statistics.request.GetReviewDays;
import ankiconnect.statistics.request.GetSummary;
import ankiconnect.statistics.request.GetToday;
import ankiconnect.statistics.response.ReviewCount;
import ankiconnect.statistics.response.ReviewDay;
import ankiconnect.statistics.response.StatisticsHtml;
import ankiconnect.statistics.response.StatisticsSummary;
import ankiconnect.shared.Reference;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * The {@code statistics.*} endpoint group; obtain it via {@link AnkiConnect#statistics()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #getStatisticsHtml(GetHtml)} calls {@code statistics.getHtml}.</p>
 */
public class Statistics extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Statistics.class);

    public Statistics(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Reads the collection's statistics report ({@code statistics.getHtml}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public StatisticsHtml getStatisticsHtml(GetHtml params) {
        log.info("Getting statistics HTML");
        return request("statistics.getHtml", params, StatisticsHtml.class).result();
    }

    /**
     * Convenience overload of {@link #getStatisticsHtml(GetHtml)} for the whole collection.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public StatisticsHtml getStatisticsHtml() {
        return getStatisticsHtml(GetHtml.of());
    }

    /**
     * Convenience overload of {@link #getStatisticsHtml(GetHtml)} for a single deck.
     *
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public StatisticsHtml getStatisticsHtml(Reference deck) {
        return getStatisticsHtml(GetHtml.of(deck));
    }

    /**
     * Reads per-day review counts, newest first ({@code statistics.getReviewDays}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<ReviewDay> getReviewDays() {
        log.info("Getting review days");
        return request("statistics.getReviewDays", new GetReviewDays(null),
                new TypeReference<AnkiConnectResponse<List<ReviewDay>>>() { }).result();
    }

    /**
     * Reads collection or deck statistics ({@code statistics.getSummary}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public StatisticsSummary getStatisticsSummary(GetSummary params) {
        log.info("Getting statistics summary");
        return request("statistics.getSummary", params, StatisticsSummary.class).result();
    }

    /**
     * Convenience overload of {@link #getStatisticsSummary(GetSummary)} for the whole collection.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public StatisticsSummary getStatisticsSummary() {
        return getStatisticsSummary(GetSummary.of());
    }

    /**
     * Convenience overload of {@link #getStatisticsSummary(GetSummary)} for a single deck.
     *
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public StatisticsSummary getStatisticsSummary(Reference deck) {
        return getStatisticsSummary(GetSummary.of(deck));
    }

    /**
     * Reads today's review statistics ({@code statistics.getToday}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public ReviewCount getTodayStatistics() {
        log.info("Getting today's statistics");
        return request("statistics.getToday", new GetToday(null), ReviewCount.class).result();
    }
}