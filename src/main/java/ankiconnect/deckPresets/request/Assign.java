package ankiconnect.deckPresets.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code deckPresets.assign}: assign a preset to decks and update their dependent
 * cards.
 *
 * @param decks the decks to assign the preset to
 * @param preset the preset to assign
 * @param rescheduleFsrs whether to reschedule existing cards under the new preset;
 *                       {@code null} applies the API default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Assign(List<Reference> decks, Reference preset, Boolean rescheduleFsrs, SessionId session) {

    public Assign {
        Objects.requireNonNull(decks, "decks must not be null");
        Objects.requireNonNull(preset, "preset must not be null");
    }

    /**
     * Creates a request without FSRS rescheduling.
     */
    public static Assign of(List<Reference> decks, Reference preset) {
        return new Assign(decks, preset, null, null);
    }

    public Assign withRescheduleFsrs(boolean rescheduleFsrs) {
        return new Assign(decks, preset, rescheduleFsrs, session);
    }

    public Assign withSession(SessionId session) {
        return new Assign(decks, preset, rescheduleFsrs, session);
    }
}