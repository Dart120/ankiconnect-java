package ankiconnect.media.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code media.store}: store a media file. Runs as an operation.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Store(String filename,
                    MediaSource source,
                    Collision collision,
                    SkipIfHash skipIfHash,
                    SessionId session) {

    public Store {
        MediaFilenames.check(filename);
        Objects.requireNonNull(source, "source must not be null");
    }

    /**
     * Creates a request with the default collision handling.
     */
    public static Store of(String filename, MediaSource source) {
        return new Store(filename, source, null, null, null);
    }

    public Store withCollision(Collision collision) {
        return new Store(filename, source, collision, skipIfHash, session);
    }

    public Store withSkipIfHash(SkipIfHash skipIfHash) {
        return new Store(filename, source, collision, skipIfHash, session);
    }

    public Store withSession(SessionId session) {
        return new Store(filename, source, collision, skipIfHash, session);
    }
}