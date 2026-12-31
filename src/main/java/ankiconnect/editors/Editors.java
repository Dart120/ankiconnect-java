package ankiconnect.editors;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.editors.request.OpenAdd;
import ankiconnect.editors.request.OpenNote;
import ankiconnect.editors.request.UpdateDraft;
import ankiconnect.editors.response.EditorState;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code editors.*} endpoint group; obtain it via {@link AnkiConnect#editors()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #openAddEditor(OpenAdd)} calls {@code editors.openAdd}.</p>
 *
 * <p>This group drives Anki's GUI, so it has unit tests only, not integration tests: the
 * endpoints mutate shared window state, complete on Qt's event loop rather than on a promise,
 * and only behave predictably while a GUI session is active. The library-side risk here —
 * request validation, DTO shape, and wiring — is covered by the unit tests.</p>
 *
 * <p>All three methods run as operations: they return an {@link OperationHandle} whose result
 * is an {@link EditorState}.</p>
 */
public class Editors extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Editors.class);

    public Editors(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Opens the add editor ({@code editors.openAdd}).
     *
     * <p>The operation's result is an {@link EditorState}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle openAddEditor(OpenAdd params) {
        log.info("Opening the add editor");
        return request("editors.openAdd", params, OperationHandle.class).result();
    }

    /**
     * Opens the note editor ({@code editors.openNote}).
     *
     * <p>The operation's result is an {@link EditorState}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the note does not exist or the API returns an error
     */
    public OperationHandle openNoteEditor(OpenNote params) {
        log.info("Opening the note editor");
        return request("editors.openNote", params, OperationHandle.class).result();
    }

    /**
     * Changes an open editor's draft ({@code editors.updateDraft}).
     *
     * <p>The operation's result is an {@link EditorState}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the editor does not exist or the API returns an error
     */
    public OperationHandle updateDraft(UpdateDraft params) {
        log.info("Updating draft {}", params.editorId());
        return request("editors.updateDraft", params, OperationHandle.class).result();
    }
}