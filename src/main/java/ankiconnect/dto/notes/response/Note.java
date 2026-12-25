package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.EntitySummary;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;

/**
 * A note as returned by the API.
 *
 * @param id the note id
 * @param noteType the note's note type
 * @param fields the field values, keyed by field name
 * @param tags the note's tags
 * @param cardIds the ids of the note's cards
 * @param modifiedAt when the note was last modified, as an ISO-8601 string
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Note(EntityId id,
                   EntitySummary noteType,
                   Map<String, String> fields,
                   List<String> tags,
                   List<EntityId> cardIds,
                   String modifiedAt) {
}