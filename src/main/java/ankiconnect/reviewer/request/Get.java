package ankiconnect.reviewer.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code reviewer.get}: read the reviewer's state.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(SessionId session) {
}
