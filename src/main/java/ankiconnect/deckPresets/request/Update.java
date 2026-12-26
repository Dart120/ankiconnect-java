package ankiconnect.deckPresets.request;

import ankiconnect.deckPresets.response.PresetPatch;
import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code deckPresets.update}: rename and/or change a preset's settings. At least
 * one of name or settings must be given.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Update(Reference preset,
                     String name,
                     PresetPatch settings,
                     Boolean rescheduleFsrs,
                     SessionId session) {

    public Update {
        Objects.requireNonNull(preset, "preset must not be null");
        if (name == null && settings == null) {
            throw new IllegalStateException("Either name or settings must be given");
        }
    }

    /**
     * Creates a request for the given preset.
     */
    public static Update of(Reference preset) {
        return new Update(preset, null, null, null, null);
    }

    public Update withName(String name) {
        return new Update(preset, name, settings, rescheduleFsrs, session);
    }

    public Update withSettings(PresetPatch settings) {
        return new Update(preset, name, settings, rescheduleFsrs, session);
    }

    public Update withRescheduleFsrs(boolean rescheduleFsrs) {
        return new Update(preset, name, settings, rescheduleFsrs, session);
    }

    public Update withSession(SessionId session) {
        return new Update(preset, name, settings, rescheduleFsrs, session);
    }
}