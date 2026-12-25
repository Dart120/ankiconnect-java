package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code notes.validateMany} response: either a validation result or an error.
 *
 * @param index the position of the corresponding input note
 * @param result the validation result, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteValidationItem(int index, Validation result, ApiError error) {

    /** @return whether this element represents a note that could not be validated */
    public boolean isError() {
        return error != null;
    }
}