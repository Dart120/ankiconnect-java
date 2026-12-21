package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Reference(String id, String name) {
    public Reference {
        if (Objects.nonNull(id) && Objects.nonNull(name)){
            throw new IllegalStateException("Either id or name can be defined");
        }
    }
}
