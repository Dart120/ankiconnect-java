package ankiconnect.scheduling.response;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.Rating;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The scheduler's predicted answers for a card.
 *
 * @param cardId the predicted card
 * @param source always {@code scheduler}
 * @param stateToken a token for the predicted state, invalidated by relevant writes
 * @param answers the predicted answers, one per rating
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Predictions(EntityId cardId,
                          String source,
                          String stateToken,
                          List<Prediction> answers) {
}