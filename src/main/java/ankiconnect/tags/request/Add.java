package ankiconnect.tags.request;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code tags.add}: add tags on selected notes.
 *
 * @param noteIds the notes to add the tags to
 * @param tags the tags to add
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Add(List<EntityId> noteIds, List<String> tags, SessionId session) {

    public Add {
        Objects.requireNonNull(noteIds, "noteIds must not be null");
        Objects.requireNonNull(tags, "tags must not be null");
    }

    /**
     * Creates a request without a session.
     *
     * @param noteIds the notes to add the tags to
     * @param tags the tags to add
     */
    public static Add of(List<EntityId> noteIds, List<String> tags) {
        return new Add(noteIds, tags, null);
    }
}