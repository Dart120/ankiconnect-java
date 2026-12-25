package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code notes.getMany} response: either a note or an error.
 *
 * @param index the position of the corresponding input id
 * @param result the note, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteGetItem(int index, Note result, ApiError error) {

    /** @return whether this element represents a failed retrieval */
    public boolean isError() {
        return error != null;
    }
}