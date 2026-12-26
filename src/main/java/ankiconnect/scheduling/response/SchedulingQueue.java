package ankiconnect.scheduling.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The queue of the currently selected deck.
 *
 * @param cards the queued cards, up to the fetch limit
 * @param newCount the number of new cards in the deck
 * @param learningCount the number of learning cards in the deck
 * @param reviewCount the number of review cards in the deck
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record SchedulingQueue(List<QueuedCard> cards,
                              int newCount,
                              int learningCount,
                              int reviewCount) {
}