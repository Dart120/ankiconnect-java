package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record EntityId(String id) {
    @JsonValue
    public String id() {
        return id;
    }

    @JsonCreator
    public static EntityId from(String id) {
        return new EntityId(id);
    }
}
