package ankiconnect;

import ankiconnect.dto.notes.request.Convert;
import ankiconnect.dto.notes.request.Create;
import ankiconnect.dto.notes.request.CreateMany;
import ankiconnect.dto.notes.request.Delete;
import ankiconnect.dto.notes.request.FindEmpty;
import ankiconnect.dto.notes.request.Get;
import ankiconnect.dto.notes.request.GetMany;
import ankiconnect.dto.notes.request.PlanConversion;
import ankiconnect.dto.notes.request.Search;
import ankiconnect.dto.notes.request.Update;
import ankiconnect.dto.notes.request.Validate;
import ankiconnect.dto.notes.request.ValidateMany;
import ankiconnect.dto.notes.response.ConversionPlan;
import ankiconnect.dto.notes.response.Note;
import ankiconnect.dto.notes.response.NoteCreated;
import ankiconnect.dto.notes.response.NoteCreationItem;
import ankiconnect.dto.notes.response.NoteDeleteItem;
import ankiconnect.dto.notes.response.NoteGetItem;
import ankiconnect.dto.notes.response.NoteValidationItem;
import ankiconnect.dto.notes.response.Validation;
import ankiconnect.dto.shared.Count;
import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.IdPage;
import ankiconnect.dto.shared.Items;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Java client for the <a href="https://foosoft.net/projects/anki-connect/">AnkiConnect</a> v1 API.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #searchNotes(Search)} calls {@code notes.search}. Requests are sent as JSON-RPC 2.0
 * envelopes over HTTP to {@code /api/v1} on the AnkiConnect host.</p>
 *
 * <p>Error handling works on two levels:</p>
 * <ul>
 *   <li>Top-level API errors (and transport failures) throw {@link AnkiConnectException}, which
 *       carries the structured {@link ankiconnect.dto.shared.ApiError} when the API returned one.</li>
 *   <li>Batch endpoints ({@link #getNotesMany(GetMany)}, {@link #validateNotesMany(ValidateMany)},
 *       {@link #createNotesMany(CreateMany)}, {@link #deleteNotes(Delete)}) return one result item
 *       per input element; failed elements carry their own {@link ankiconnect.dto.shared.ApiError}
 *       instead of throwing.</li>
 * </ul>
 *
 * <p>Currently implemented: the {@code notes.*} endpoints. Other endpoint groups (decks, cards,
 * models, ...) are not yet covered.</p>
 */
public class AnkiConnect {

    private static final Logger log = LoggerFactory.getLogger(AnkiConnect.class);

    private final AnkiConnectHttpClient client;

    /**
     * Creates a client for AnkiConnect running on {@code localhost:8765} (the plugin's default).
     */
    public AnkiConnect() {
        this("localhost", 8765);
    }

    /**
     * Creates a client for AnkiConnect at the given host and port.
     *
     * @param bindAddress the AnkiConnect host, e.g. {@code "localhost"}
     * @param bindPort the AnkiConnect port, typically {@code 8765}
     */
    public AnkiConnect(String bindAddress, Integer bindPort) {
        this(bindAddress, bindPort, null);
    }

    /**
     * Creates a client for AnkiConnect at the given host and port, authenticating with an API key.
     *
     * @param bindAddress the AnkiConnect host
     * @param bindPort the AnkiConnect port
     * @param apiKey the API key configured in AnkiConnect, or {@code null} for none
     */
    public AnkiConnect(String bindAddress, Integer bindPort, String apiKey) {
        this(new AnkiConnectHttpClient(bindAddress, bindPort, apiKey));
    }

    /**
     * Creates a client backed by the given HTTP client.
     */
    AnkiConnect(AnkiConnectHttpClient client) {
        this.client = client;
    }

    /**
     * Creates a note together with its first card ({@code notes.create}).
     *
     * @param params the note to create: note type, deck, field values, plus optional tags,
     *               duplicate policy, and session
     * @return the id of the created note and the ids of its cards
     * @throws AnkiConnectException if the API returns an error
     */
    public NoteCreated createCard(Create params){
        log.info("Creating card");
        return request("notes.create", params, NoteCreated.class).result();
    }

    /**
     * Retrieves a single note by id ({@code notes.get}).
     *
     * @param params the request, carrying the note id and an optional session
     * @return the note
     * @throws AnkiConnectException if the note does not exist or the API returns an error
     */
    public Note getNote(Get params) {
        log.info("Getting note {}", params.id());
        return request("notes.get", params, Note.class).result();
    }

    /**
     * Convenience overload of {@link #getNote(Get)} for a bare note id.
     *
     * @param id the note id
     * @return the note
     * @throws AnkiConnectException if the note does not exist or the API returns an error
     */
    public Note getNote(EntityId id) {
        return getNote(Get.defaultGet(id));
    }

    /**
     * Retrieves multiple notes in one call ({@code notes.getMany}).
     *
     * <p>Items are returned in the order of the requested ids; an element that could not be
     * retrieved carries an error instead of a note (see {@link NoteGetItem#isError()}).</p>
     *
     * @param params the request, carrying the note ids and an optional session
     * @return one item per requested id
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<NoteGetItem> getNotesMany(GetMany params) {
        log.info("Getting {} notes", params.ids().size());
        return request("notes.getMany", params, new TypeReference<AnkiConnectResponse<Items<NoteGetItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #getNotesMany(GetMany)} for a bare list of note ids.
     *
     * @param ids the note ids to retrieve
     * @return one item per requested id
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<NoteGetItem> getNotesMany(List<EntityId> ids) {
        return getNotesMany(GetMany.of(ids));
    }

    /**
     * Searches notes with an Anki search query ({@code notes.search}).
     *
     * <p>The query syntax matches the Anki browser; see
     * <a href="https://docs.ankiweb.net/searching.html">the Anki searching documentation</a>.</p>
     *
     * @param params the query plus optional limit, cursor, sort order, and session
     * @return a page of matching note ids and the cursor for the next page
     * @throws AnkiConnectException if the API returns an error
     */
    public IdPage searchNotes(Search params) {
        log.info("Searching notes with query: {}", params.query());
        return request("notes.search", params, new TypeReference<AnkiConnectResponse<IdPage>>() { }).result();
    }

    /**
     * Convenience overload of {@link #searchNotes(Search)} for a bare query string.
     *
     * @param query the Anki search query, e.g. {@code "deck:Default"}
     * @return a page of matching note ids and the cursor for the next page
     * @throws AnkiConnectException if the API returns an error
     */
    public IdPage searchNotes(String query) {
        return searchNotes(Search.of(query));
    }

    /**
     * Validates a note without creating it ({@code notes.validate}).
     *
     * @param params the note input to validate
     * @return whether the note is valid, plus any issues and duplicate note ids found
     * @throws AnkiConnectException if the API returns an error
     */
    public Validation validateNote(Validate params) {
        log.info("Validating note");
        return request("notes.validate", params, new TypeReference<AnkiConnectResponse<Validation>>() { }).result();
    }

    /**
     * Validates multiple notes in one call ({@code notes.validateMany}).
     *
     * <p>Items correspond to the input notes by index; an element that could not be validated
     * carries an error (see {@link NoteValidationItem#isError()}).</p>
     *
     * @param params the notes to validate and an optional session
     * @return one validation item per input note
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<NoteValidationItem> validateNotesMany(ValidateMany params) {
        log.info("Validating {} notes", params.notes().size());
        return request("notes.validateMany", params, new TypeReference<AnkiConnectResponse<Items<NoteValidationItem>>>() { }).result().items();
    }

    /**
     * Creates multiple notes in one call ({@code notes.createMany}).
     *
     * <p>Items correspond to the input notes by index; a creation that failed carries an error
     * (see {@link NoteCreationItem#isError()}).</p>
     *
     * @param params the notes to create, plus optional atomicity and session settings
     * @return one creation item per input note
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<NoteCreationItem> createNotesMany(CreateMany params) {
        log.info("Creating {} notes", params.notes().size());
        return request("notes.createMany", params, new TypeReference<AnkiConnectResponse<Items<NoteCreationItem>>>() { }).result().items();
    }

    /**
     * Updates the fields and/or tags of an existing note ({@code notes.update}).
     *
     * @param params the note id and the patch to apply
     * @return the updated note
     * @throws AnkiConnectException if the note does not exist or the API returns an error
     */
    public Note updateNote(Update params) {
        log.info("Updating note {}", params.id());
        return request("notes.update", params, new TypeReference<AnkiConnectResponse<Note>>() { }).result();
    }

    /**
     * Deletes notes ({@code notes.delete}).
     *
     * <p>Items correspond to the input ids by index; a deletion that failed carries an error
     * (see {@link NoteDeleteItem#isError()}).</p>
     *
     * @param params the note ids to delete and an optional session
     * @return one item per requested id
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<NoteDeleteItem> deleteNotes(Delete params) {
        log.info("Deleting {} notes", params.ids().size());
        return request("notes.delete", params, new TypeReference<AnkiConnectResponse<Items<NoteDeleteItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #deleteNotes(Delete)} for a bare list of note ids.
     *
     * @param ids the note ids to delete
     * @return one item per requested id
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<NoteDeleteItem> deleteNotes(List<EntityId> ids) {
        return deleteNotes(Delete.of(ids));
    }

    /**
     * Plans converting notes to another note type without applying it yet
     * ({@code notes.planConversion}).
     *
     * @param params the notes to convert, their target note type, and field mapping
     * @return the conversion plan, including the token needed to execute it
     * @throws AnkiConnectException if the API returns an error
     */
    public ConversionPlan planConversion(PlanConversion params) {
        log.info("Planning note conversion");
        return request("notes.planConversion", params, new TypeReference<AnkiConnectResponse<ConversionPlan>>() { }).result();
    }

    /**
     * Executes a previously planned note conversion ({@code notes.convert}).
     *
     * @param params the planned conversion to execute
     * @return how many notes were changed
     * @throws AnkiConnectException if the API returns an error
     */
    public Count convertNotes(Convert params) {
        log.info("Converting {} notes", params.ids().size());
        return request("notes.convert", params, new TypeReference<AnkiConnectResponse<Count>>() { }).result();
    }

    /**
     * Finds notes matching an "empty" criterion, such as notes without any cards
     * ({@code notes.findEmpty}).
     *
     * @param params the criterion plus optional query, limit, cursor, and session
     * @return a page of matching note ids and the cursor for the next page
     * @throws AnkiConnectException if the API returns an error
     */
    public IdPage findEmptyNotes(FindEmpty params) {
        log.info("Finding notes by criterion: {}", params.criterion());
        return request("notes.findEmpty", params, new TypeReference<AnkiConnectResponse<IdPage>>() { }).result();
    }

    /**
     * Sends a request with a plain result type and throws on top-level API errors.
     */
    private <P, R> AnkiConnectResponse<R> request(String method, P params, Class<R> responseType) {
        AnkiConnectResponse<R> response = client.request(method, params, responseType);
        if (response.error() != null) {
            throw new AnkiConnectException(response.error());
        }
        return response;
    }

    /**
     * Sends a request with a generic result type (via {@link TypeReference}) and throws on
     * top-level API errors.
     */
    private <P, R> AnkiConnectResponse<R> request(String method, P params, TypeReference<AnkiConnectResponse<R>> responseType) {
        AnkiConnectResponse<R> response = client.request(method, params, responseType);
        if (response.error() != null) {
            throw new AnkiConnectException(response.error());
        }
        return response;
    }
}
