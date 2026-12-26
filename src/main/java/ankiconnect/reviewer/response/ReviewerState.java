package ankiconnect.reviewer.response;

import ankiconnect.cards.response.Card;
import ankiconnect.cards.response.RenderedCard;
import ankiconnect.scheduling.response.Prediction;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The state of the reviewer.
 *
 * @param active whether the reviewer is showing a card
 * @param card the shown card, or {@code null} when none
 * @param rendered the shown card's rendering, or {@code null} when none
 * @param side which side of the card is shown
 * @param stateToken a token for the current state, for the state-token endpoints, or
 *                   {@code null} when none
 * @param answers the scheduler's predicted answers for the shown card
 * @param source always {@code reviewer}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ReviewerState(boolean active,
                            Card card,
                            RenderedCard rendered,
                            ReviewerSide side,
                            String stateToken,
                            List<Prediction> answers,
                            String source) {
}