package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * A lightweight reference to an entity: its id and name.
 *
 * @param id the entity id, or {@code null} when unknown
 * @param name the entity name; must not be empty
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record EntitySummary(EntityId id, String name) {
    public EntitySummary{
        if (name.isEmpty()){
            throw new IllegalStateException("Field name my have at least one character");
        }
    }
}
