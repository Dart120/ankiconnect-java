package ankiconnect.cards.response;

import ankiconnect.shared.Ack;
import ankiconnect.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code cards.move} response: either an acknowledgement or an error.
 *
 * @param index the position of the corresponding input card
 * @param result the acknowledgement, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record CardMoveItem(int index, Ack result, ApiError error) {

    /** @return whether this element represents a failed move */
    public boolean isError() {
        return error != null;
    }
}