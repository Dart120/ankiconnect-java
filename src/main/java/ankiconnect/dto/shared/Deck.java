package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Deck(EntityId id, String name, Kind kind, EntityId presetId) {

    public Deck {
        Objects.requireNonNull(name, "name must not be null");
    }

    public static Deck defaultDeck(String name) {
        return new Deck(null, name, null, null);
    }

    public Deck withId(EntityId id) {
        return new Deck(id, name, kind, presetId);
    }

    public Deck withName(String name) {
        return new Deck(id, name, kind, presetId);
    }

    public Deck withKind(Kind kind) {
        return new Deck(id, name, kind, presetId);
    }

    public Deck withPresetId(EntityId presetId) {
        return new Deck(id, name, kind, presetId);
    }
}
