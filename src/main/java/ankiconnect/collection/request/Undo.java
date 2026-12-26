package ankiconnect.collection.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code collection.undo}: undo the current Anki undo entry.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Undo(SessionId session) {
}