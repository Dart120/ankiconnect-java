package ankiconnect.application.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The result of {@code application.exit}: whether the exit was accepted. Anki shuts down
 * afterwards, so the connection usually drops before the response arrives.
 *
 * @param accepted always {@code true} when returned
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ExitResult(boolean accepted) {
}