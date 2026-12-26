package ankiconnect.media.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code media.delete}: delete a media file.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Delete(String filename, SessionId session) {

    public Delete {
        MediaFilenames.check(filename);
    }

    /**
     * Creates a request without a session.
     */
    public static Delete of(String filename) {
        return new Delete(filename, null);
    }

    public Delete withSession(SessionId session) {
        return new Delete(filename, session);
    }
}