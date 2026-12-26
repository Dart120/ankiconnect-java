package ankiconnect.noteTypes.response;

import ankiconnect.shared.Ack;
import ankiconnect.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code noteTypes.deleteUnused} response: either an acknowledgement or an
 * error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteTypeCleanupItem(int index, Ack result, ApiError error) {

    /** @return whether this element represents a failed deletion */
    public boolean isError() {
        return error != null;
    }
}