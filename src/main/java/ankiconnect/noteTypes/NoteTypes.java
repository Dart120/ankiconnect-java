package ankiconnect.noteTypes;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.noteTypes.request.Create;
import ankiconnect.noteTypes.request.DeleteUnused;
import ankiconnect.noteTypes.request.EditStructure;
import ankiconnect.noteTypes.request.Get;
import ankiconnect.noteTypes.request.ReplaceText;
import ankiconnect.noteTypes.request.Update;
import ankiconnect.noteTypes.response.NoteType;
import ankiconnect.noteTypes.response.NoteTypeCleanupItem;
import ankiconnect.noteTypes.response.TemplateUsage;
import ankiconnect.shared.Count;
import ankiconnect.shared.EntitySummary;
import ankiconnect.shared.Items;
import ankiconnect.shared.Reference;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * The {@code noteTypes.*} endpoint group; obtain it via {@link AnkiConnect#noteTypes()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #listNoteTypes()} calls {@code noteTypes.list}.</p>
 */
public class NoteTypes extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(NoteTypes.class);

    public NoteTypes(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Lists the note types in name order ({@code noteTypes.list}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<EntitySummary> listNoteTypes() {
        log.info("Listing note types");
        return request("noteTypes.list", Map.of(), new TypeReference<AnkiConnectResponse<List<EntitySummary>>>() { }).result();
    }

    /**
     * Reads a note type's ordered fields, templates, and styling ({@code noteTypes.get}).
     *
     * @throws AnkiConnectException if the note type does not exist or the API returns an error
     */
    public NoteType getNoteType(Get params) {
        log.info("Getting note type {}", params.noteType());
        return request("noteTypes.get", params, NoteType.class).result();
    }

    /**
     * Convenience overload of {@link #getNoteType(Get)} for a bare note type reference.
     *
     * @throws AnkiConnectException if the note type does not exist or the API returns an error
     */
    public NoteType getNoteType(Reference noteType) {
        return getNoteType(Get.of(noteType));
    }

    /**
     * Creates a normal or cloze note type ({@code noteTypes.create}).
     *
     * @throws AnkiConnectException if a field or template name repeats another, or the API
     *              returns an error
     */
    public NoteType createNoteType(Create params) {
        log.info("Creating note type {}", params.name());
        return request("noteTypes.create", params, NoteType.class).result();
    }

    /**
     * Updates a note type's nonstructural settings ({@code noteTypes.update}).
     *
     * @throws AnkiConnectException if the note type does not exist or the API returns an error
     */
    public NoteType updateNoteType(Update params) {
        log.info("Updating note type {}", params.noteType());
        return request("noteTypes.update", params, NoteType.class).result();
    }

    /**
     * Applies ordered structural edits to a note type ({@code noteTypes.editStructure}).
     *
     * <p>All edits are validated on a copy before saving; removing the last field or template is
     * rejected.</p>
     *
     * @throws AnkiConnectException if an edit is invalid or the API returns an error
     */
    public NoteType editNoteTypeStructure(EditStructure params) {
        log.info("Applying {} structural edits to note type {}", params.edits().size(),
                params.noteType());
        return request("noteTypes.editStructure", params, NoteType.class).result();
    }

    /**
     * Inspects the fields referenced by each template's question and answer HTML
     * ({@code noteTypes.getTemplateUsage}).
     *
     * @throws AnkiConnectException if the note type does not exist or the API returns an error
     */
    public List<TemplateUsage> getTemplateUsage(Get params) {
        log.info("Getting template usage for note type {}", params.noteType());
        return request("noteTypes.getTemplateUsage", params, new TypeReference<AnkiConnectResponse<List<TemplateUsage>>>() { }).result();
    }

    /**
     * Replaces literal text in the templates of explicit note types or all note types
     * ({@code noteTypes.replaceText}). The returned count counts changed note types, not
     * occurrences.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public Count replaceNoteTypeText(ReplaceText params) {
        log.info("Replacing text in note types");
        return request("noteTypes.replaceText", params, Count.class).result();
    }

    /**
     * Deletes the explicitly selected note types whose use count is zero
     * ({@code noteTypes.deleteUnused}).
     *
     * <p>Items correspond to the input note types by index; a failure carries an error (see
     * {@link NoteTypeCleanupItem#isError()}).</p>
     *
     * @return one item per input note type
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<NoteTypeCleanupItem> deleteUnusedNoteTypes(DeleteUnused params) {
        log.info("Deleting {} unused note types", params.noteTypes().size());
        return request("noteTypes.deleteUnused", params, new TypeReference<AnkiConnectResponse<Items<NoteTypeCleanupItem>>>() { }).result().items();
    }
}