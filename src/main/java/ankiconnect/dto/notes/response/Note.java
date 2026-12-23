package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.EntitySummary;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Note(EntityId id,
                   EntitySummary noteType,
                   Map<String, String> fields,
                   List<String> tags,
                   List<EntityId> cardIds,
                   String modifiedAt) {
}