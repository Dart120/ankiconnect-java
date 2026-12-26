package ankiconnect.media.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code media.get}: read a media file's bytes.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Get(String filename, SessionId session) {

    public Get {
        MediaFilenames.check(filename);
    }

    /**
     * Creates a request without a session.
     */
    public static Get of(String filename) {
        return new Get(filename, null);
    }

    public Get withSession(SessionId session) {
        return new Get(filename, session);
    }
}