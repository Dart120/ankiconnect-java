package ankiconnect.application.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code application.importFile}: import a file. Omitting the path opens the
 * native file picker instead. Runs as an operation.
 *
 * @param path the path of the file to import, or {@code null} to open the native file picker
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ImportFile(String path, SessionId session) {

    public ImportFile {
        if (path != null && path.isEmpty()) {
            throw new IllegalStateException("path cannot be empty");
        }
    }

    /**
     * Creates a request for the given path.
     */
    public static ImportFile of(String path) {
        return new ImportFile(path, null);
    }

    /**
     * Creates a request that opens the native file picker.
     */
    public static ImportFile interactive() {
        return new ImportFile(null, null);
    }

    public ImportFile withSession(SessionId session) {
        return new ImportFile(path, session);
    }
}