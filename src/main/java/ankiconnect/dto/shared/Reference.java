package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Objects;

/**
 * A reference to an entity (note type, deck, ...) by either its id or its name.
 *
 * <p>Setting both {@code id} and {@code name} is rejected.</p>
 *
 * @param id the entity id, or {@code null}
 * @param name the entity name, or {@code null}
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Reference(String id, String name) {
    public Reference {
        if (Objects.nonNull(id) && Objects.nonNull(name)){
            throw new IllegalStateException("Either id or name can be defined");
        }
    }
}
