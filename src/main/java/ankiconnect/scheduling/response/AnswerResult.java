package ankiconnect.scheduling.response;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SchedulingState;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The result of answering a card.
 *
 * @param cardId the answered card
 * @param reviewId the recorded review, or {@code null} when no review log entry was written
 * @param scheduling the card's scheduling state after the answer
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record AnswerResult(EntityId cardId, EntityId reviewId, SchedulingState scheduling) {
}