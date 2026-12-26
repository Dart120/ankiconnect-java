package ankiconnect.cards.response;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.EntitySummary;
import ankiconnect.shared.SchedulingState;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;

/**
 * A card, as returned by {@code cards.get} and {@code cards.getMany}.
 *
 * @param noteId the id of the note the card belongs to
 * @param deck the deck the card currently sits in
 * @param homeDeck the deck the card's note belongs to, or {@code null} when not applicable
 * @param templateIndex the index of the note type's template this card renders
 * @param flags the user flag, from 0 (no flag) to 7
 * @param modifiedAt the time the card was last modified
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Card(EntityId id,
                   EntityId noteId,
                   EntitySummary deck,
                   EntitySummary homeDeck,
                   int templateIndex,
                   int flags,
                   Instant modifiedAt,
                   SchedulingState scheduling) {
}