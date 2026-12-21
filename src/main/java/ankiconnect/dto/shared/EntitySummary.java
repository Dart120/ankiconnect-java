package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record EntitySummary(EntityId id, String name) {
    public EntitySummary{
        if (name.isEmpty()){
            throw new IllegalStateException("Field name my have at least one character");
        }
    }
}
