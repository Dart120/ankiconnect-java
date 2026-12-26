package ankiconnect.scheduling.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Whether a card is due.
 *
 * @param cardId the card
 * @param dueNow whether the card is due now, excluding learn-ahead and suspended/buried queues
 * @param available whether the card is available, ignoring daily deck limits
 * @param learnAhead whether the card is available through learn-ahead
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DueInfo(EntityId cardId, boolean dueNow, boolean available, boolean learnAhead) {
}