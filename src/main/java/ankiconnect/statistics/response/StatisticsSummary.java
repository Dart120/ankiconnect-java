package ankiconnect.statistics.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Statistics about a collection or a single deck.
 *
 * @param cardCount the number of cards
 * @param noteCount the number of notes
 * @param reviewCount the number of reviews
 * @param reviewTimeMs the total review time, in milliseconds
 * @param newCount the number of new cards
 * @param learningCount the number of learning cards
 * @param reviewCardCount the number of review cards
 * @param suspendedCount the number of suspended cards
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record StatisticsSummary(int cardCount,
                                int noteCount,
                                int reviewCount,
                                long reviewTimeMs,
                                int newCount,
                                int learningCount,
                                int reviewCardCount,
                                int suspendedCount) {
}