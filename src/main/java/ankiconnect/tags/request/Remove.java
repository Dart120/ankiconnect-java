package ankiconnect.tags.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code tags.remove}: remove tags on selected notes.
 *
 * @param noteIds the notes to remove the tags from
 * @param tags the tags to remove
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Remove(List<EntityId> noteIds, List<String> tags, SessionId session) {

    public Remove {
        Objects.requireNonNull(noteIds, "noteIds must not be null");
        Objects.requireNonNull(tags, "tags must not be null");
    }

    /**
     * Creates a request without a session.
     *
     * @param noteIds the notes to remove the tags from
     */
    public static Remove of(List<EntityId> noteIds, List<String> tags) {
        return new Remove(noteIds, tags, null);
    }
}