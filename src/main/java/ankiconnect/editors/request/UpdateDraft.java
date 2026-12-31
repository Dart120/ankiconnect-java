package ankiconnect.editors.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code editors.updateDraft}: change an open editor's draft. Runs as an
 * operation.
 *
 * @param editorId the id of the editor to update
 * @param patch the properties to change
 * @param mode how {@code patch}'s tags apply to the draft's existing tags; {@code null} applies
 *             the API default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateDraft(String editorId, EditorPatch patch, DraftMode mode, SessionId session) {

    public UpdateDraft {
        Objects.requireNonNull(editorId, "editorId must not be null");
        Objects.requireNonNull(patch, "patch must not be null");
    }

    /**
     * Creates a request that replaces the patched properties.
     */
    public static UpdateDraft of(String editorId, EditorPatch patch) {
        return new UpdateDraft(editorId, patch, null, null);
    }

    public UpdateDraft withMode(DraftMode mode) {
        return new UpdateDraft(editorId, patch, mode, session);
    }

    public UpdateDraft withSession(SessionId session) {
        return new UpdateDraft(editorId, patch, mode, session);
    }
}