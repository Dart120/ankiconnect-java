package ankiconnect.packages.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code packages.import}: import an {@code .apkg} file. Runs as an operation.
 *
 * @param path the path of the {@code .apkg} file to import
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Import(String path, SessionId session) {

    public Import {
        Objects.requireNonNull(path, "path must not be null");
        if (path.isEmpty()) {
            throw new IllegalStateException("path cannot be empty");
        }
    }

    /**
     * Creates a request without a session.
     */
    public static Import of(String path) {
        return new Import(path, null);
    }

    public Import withSession(SessionId session) {
        return new Import(path, session);
    }
}