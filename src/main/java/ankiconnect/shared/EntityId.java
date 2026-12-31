package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * A unique identifier for an Anki entity (note, card, deck, ...).
 *
 * <p>Serializes as the bare id string on the wire.</p>
 *
 * @param id the bare id string
 */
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
