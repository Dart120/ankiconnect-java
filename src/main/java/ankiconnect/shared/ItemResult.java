package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One element of a per-item response: either a result or an error, matched to the input by
 * {@code index}.
 *
 * @param <T> the type of a successful result
 * @param index the position of the corresponding input element
 * @param result the result, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ItemResult<T>(int index, T result, ApiError error) {

    /** @return whether this element represents a failed operation */
    public boolean isError() {
        return error != null;
    }
}