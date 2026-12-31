package ankiconnect.collection.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code collection.checkIntegrity}: run Anki database checks and repairs with
 * normal UI completion.
 *
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CheckIntegrity(SessionId session) {
}