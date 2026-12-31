package ankiconnect.statistics.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code statistics.getToday}: read today's review statistics.
 *
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetToday(SessionId session) {
}