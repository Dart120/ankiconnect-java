package ankiconnect.scheduling.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code scheduling.getQueue}: read the queue of the currently selected deck.
 *
 * @param fetchLimit the maximum number of queued cards to return, from 1 to 1000; {@code null}
 *                   applies the API default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetQueue(Integer fetchLimit, SessionId session) {

    public GetQueue {
        if (fetchLimit != null && (fetchLimit < 1 || fetchLimit > 1000)) {
            throw new IllegalStateException("fetchLimit must be between 1 and 1000");
        }
    }

    /**
     * Creates a request with the default fetch limit.
     */
    public static GetQueue of() {
        return new GetQueue(null, null);
    }

    /**
     * Creates a request with a fetch limit.
     */
    public static GetQueue of(int fetchLimit) {
        return new GetQueue(fetchLimit, null);
    }

    public GetQueue withSession(SessionId session) {
        return new GetQueue(fetchLimit, session);
    }
}