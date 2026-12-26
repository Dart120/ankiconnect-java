package ankiconnect.media.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code media.getDirectory}: read the collection's media directory.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetDirectory(SessionId session) {
}