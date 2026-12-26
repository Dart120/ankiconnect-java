package ankiconnect.cards.response;

import ankiconnect.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a {@code cards.getMany} response: either a card or an error.
 *
 * @param index the position of the corresponding input card
 * @param result the card, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record CardGetItem(int index, Card result, ApiError error) {

    /** @return whether this element represents a failed retrieval */
    public boolean isError() {
        return error != null;
    }
}