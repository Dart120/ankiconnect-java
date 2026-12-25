package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.Ack;
import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code notes.delete} response: either an acknowledgement or an error.
 *
 * @param index the position of the corresponding input id
 * @param result the deletion acknowledgement, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteDeleteItem(int index, Ack result, ApiError error) {

    /** @return whether this element represents a failed deletion */
    public boolean isError() {
        return error != null;
    }
}