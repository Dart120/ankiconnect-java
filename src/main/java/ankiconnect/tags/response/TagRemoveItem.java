package ankiconnect.tags.response;

import ankiconnect.shared.Ack;
import ankiconnect.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code tags.remove} response: either an acknowledgement or an error.
 *
 * @param index the position of the corresponding input note
 * @param result the acknowledgement, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record TagRemoveItem(int index, Ack result, ApiError error) {

    /** @return whether this element represents a failed removal */
    public boolean isError() {
        return error != null;
    }
}