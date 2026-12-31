package ankiconnect.decks.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The native due-tree counts and total cards for a deck, the result of
 * {@code decks.getCounts}.
 *
 * @param deckId the counted deck
 * @param newCount the number of new cards (wire key {@code "new"})
 * @param learning the number of learning cards
 * @param review the number of review cards
 * @param total the total number of cards
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DeckCounts(EntityId deckId,
                         @JsonProperty("new") int newCount,
                         int learning,
                         int review,
                         int total) {
}