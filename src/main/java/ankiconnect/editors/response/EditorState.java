package ankiconnect.editors.response;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.EntitySummary;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;

/**
 * The state of an open editor.
 *
 * @param id the editor's id, for use with {@code editors.updateDraft}
 * @param kind whether the editor adds a note or edits an existing one
 * @param variant the editor's UI variant
 * @param noteId the edited note's id, or {@code null} for add editors
 * @param deck the draft's deck, or {@code null} when unset
 * @param noteType the draft's note type
 * @param fields the draft's field values, keyed by field name
 * @param tags the draft's tags
 * @param dirty whether the draft has unsaved changes
 * @param session the editor's session, or {@code null} when none
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record EditorState(String id,
                          EditorKind kind,
                          EditorVariant variant,
                          EntityId noteId,
                          EntitySummary deck,
                          EntitySummary noteType,
                          Map<String, String> fields,
                          List<String> tags,
                          boolean dirty,
                          SessionId session) {
}