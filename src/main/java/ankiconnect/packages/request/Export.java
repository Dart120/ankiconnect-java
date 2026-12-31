package ankiconnect.packages.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code packages.export}: export a deck to an {@code .apkg} file. Runs as an
 * operation.
 *
 * @param deck the deck to export
 * @param path the path to write the {@code .apkg} file to
 * @param includeScheduling whether to include scheduling history; {@code null} applies the API
 *                          default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Export(Reference deck, String path, Boolean includeScheduling, SessionId session) {

    public Export {
        Objects.requireNonNull(deck, "deck must not be null");
        Objects.requireNonNull(path, "path must not be null");
        if (path.isEmpty()) {
            throw new IllegalStateException("path cannot be empty");
        }
    }

    /**
     * Creates a request without scheduling history.
     */
    public static Export of(Reference deck, String path) {
        return new Export(deck, path, null, null);
    }

    public Export withIncludeScheduling(boolean includeScheduling) {
        return new Export(deck, path, includeScheduling, session);
    }

    public Export withSession(SessionId session) {
        return new Export(deck, path, includeScheduling, session);
    }
}