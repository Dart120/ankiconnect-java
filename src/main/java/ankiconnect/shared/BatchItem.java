package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * One element of an {@code api.execute} batch result: either a result or an error.
 *
 * <p>The result is free-form JSON whose shape depends on the command's method; deserialize it
 * with Jackson into the matching response record.</p>
 *
 * @param index the position of the corresponding command
 * @param method the method the command ran
 * @param result the command's result, or {@code null} on error
 * @param error the error, or {@code null} on success
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record BatchItem(int index, String method, JsonNode result, ApiError error) {

    /** @return whether this element represents a failed command */
    public boolean isError() {
        return error != null;
    }
}