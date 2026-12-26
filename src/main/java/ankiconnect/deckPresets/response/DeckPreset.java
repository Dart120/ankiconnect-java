package ankiconnect.deckPresets.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;

/**
 * A deck preset: named scheduling and display settings that decks adopt.
 *
 * @param id the preset id
 * @param name the preset name
 * @param settings the preset's settings
 * @param modifiedAt when the preset last changed
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DeckPreset(EntityId id,
                         String name,
                         PresetSettings settings,
                         Instant modifiedAt) {
}