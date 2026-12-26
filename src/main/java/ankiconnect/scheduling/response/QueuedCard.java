package ankiconnect.scheduling.response;

import ankiconnect.shared.CardQueue;
import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A card in the scheduling queue.
 *
 * @param cardId the queued card
 * @param queue the queue the card sits in
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record QueuedCard(EntityId cardId, CardQueue queue) {
}