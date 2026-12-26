package ankiconnect.api.request;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Map;
import java.util.Objects;

/**
 * One command of an {@code api.execute} batch.
 *
 * @param method the API method to run, e.g. {@code "decks.list"}
 * @param params the method's parameters, or {@code null} for methods without parameters
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Command(String method, Map<String, Object> params) {

    public Command {
        Objects.requireNonNull(method, "method must not be null");
        if (method.isEmpty()) {
            throw new IllegalStateException("Method cannot be empty");
        }
    }

    /**
     * Creates a command for a method without parameters.
     *
     * @param method the API method to run
     */
    public static Command of(String method) {
        return new Command(method, null);
    }

    /**
     * Creates a command with parameters.
     *
     * @param method the API method to run
     */
    public static Command of(String method, Map<String, Object> params) {
        return new Command(method, params);
    }
}