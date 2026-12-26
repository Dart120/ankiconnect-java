package ankiconnect.media.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code media.list}: list media filenames, optionally filtered by a pattern.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ListMedia(String pattern, SessionId session) {

    public ListMedia {
        if (pattern != null) {
            MediaFilenames.check(pattern);
        }
    }

    /**
     * Creates a request listing all media files.
     */
    public static ListMedia of() {
        return new ListMedia(null, null);
    }

    /**
     * Creates a request filtering by a pattern.
     */
    public static ListMedia of(String pattern) {
        return new ListMedia(pattern, null);
    }

    public ListMedia withSession(SessionId session) {
        return new ListMedia(pattern, session);
    }
}