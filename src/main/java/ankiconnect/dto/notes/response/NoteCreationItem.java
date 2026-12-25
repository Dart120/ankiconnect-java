package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code notes.createMany} response: either the created note or an error.
 *
 * @param index the position of the corresponding input note
 * @param result the creation result, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteCreationItem(int index, NoteCreated result, ApiError error) {

    /** @return whether this element represents a failed creation */
    public boolean isError() {
        return error != null;
    }
}