package ankiconnect.browser.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The state of the card browser.
 *
 * @param open whether the browser window is open
 * @param selectedNoteIds the ids of the selected notes
 * @param selectedCardIds the ids of the selected cards
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record BrowserState(boolean open,
                           List<EntityId> selectedNoteIds,
                           List<EntityId> selectedCardIds) {
}