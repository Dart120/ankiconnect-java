package ankiconnect.deckPresets.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code deckPresets.delete}: delete a preset, explicitly reassigning dependent
 * decks first. A replacement is required when the preset is in use; the Default preset cannot be
 * deleted.
 *
 * @param preset the preset to delete
 * @param replacement the preset to reassign dependent decks to, or {@code null} when the
 *                    preset is not in use
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Delete(Reference preset, Reference replacement, SessionId session) {

    public Delete {
        Objects.requireNonNull(preset, "preset must not be null");
    }

    /**
     * Creates a request without a replacement preset.
     */
    public static Delete of(Reference preset) {
        return new Delete(preset, null, null);
    }

    /**
     * Creates a request reassigning dependent decks to the replacement preset.
     */
    public static Delete of(Reference preset, Reference replacement) {
        return new Delete(preset, replacement, null);
    }

    public Delete withSession(SessionId session) {
        return new Delete(preset, replacement, session);
    }
}