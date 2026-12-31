package ankiconnect.collection.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code collection.sync}: run one coordinated GUI/background sync.
 *
 * @param includeMedia whether to include media in the sync; {@code null} applies the API default
 *                     ({@code true}), intersected with the profile's media-sync settings
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Sync(Boolean includeMedia, SessionId session) {
}