package ankiconnect.collection.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code collection.refresh}: refresh windows, optionally invalidating supported
 * collection caches first.
 *
 * @param target what to refresh; {@code null} applies the API default ({@code "windows"})
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Refresh(RefreshTarget target, SessionId session) {
}