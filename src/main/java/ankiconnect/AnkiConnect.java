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


public class AnkiConnect {

    private static final Logger log = LoggerFactory.getLogger(AnkiConnect.class);

    private final AnkiConnectHttpClient client;

    public AnkiConnect() {
        this("localhost", 8765);
    }

    public AnkiConnect(String bindAddress, Integer bindPort) {
        this(bindAddress, bindPort, null);
    }

    public AnkiConnect(String bindAddress, Integer bindPort, String apiKey) {
        this(new AnkiConnectHttpClient(bindAddress, bindPort, apiKey));
    }

    AnkiConnect(AnkiConnectHttpClient client) {
        this.client = client;
    }

    public NoteCreated createCard(Create params){
        log.info("Creating card");
        return request("notes.create", params, NoteCreated.class).result();
    }

    public Note getNote(Get params) {
        log.info("Getting note {}", params.id());
        return request("notes.get", params, Note.class).result();
    }

    public Note getNote(EntityId id) {
        return getNote(Get.defaultGet(id));
    }

    public List<NoteGetItem> getNotesMany(GetMany params) {
        log.info("Getting {} notes", params.ids().size());
        return request("notes.getMany", params, new TypeReference<AnkiConnectResponse<Items<NoteGetItem>>>() { }).result().items();
    }

    public List<NoteGetItem> getNotesMany(List<EntityId> ids) {
        return getNotesMany(GetMany.of(ids));
    }

    public IdPage searchNotes(Search params) {
        log.info("Searching notes with query: {}", params.query());
        return request("notes.search", params, new TypeReference<AnkiConnectResponse<IdPage>>() { }).result();
    }

    public IdPage searchNotes(String query) {
        return searchNotes(Search.of(query));
    }

    public Validation validateNote(Validate params) {
        log.info("Validating note");
        return request("notes.validate", params, new TypeReference<AnkiConnectResponse<Validation>>() { }).result();
    }

    public List<NoteValidationItem> validateNotesMany(ValidateMany params) {
        log.info("Validating {} notes", params.notes().size());
        return request("notes.validateMany", params, new TypeReference<AnkiConnectResponse<Items<NoteValidationItem>>>() { }).result().items();
    }

    public List<NoteCreationItem> createNotesMany(CreateMany params) {
        log.info("Creating {} notes", params.notes().size());
        return request("notes.createMany", params, new TypeReference<AnkiConnectResponse<Items<NoteCreationItem>>>() { }).result().items();
    }

    public Note updateNote(Update params) {
        log.info("Updating note {}", params.id());
        return request("notes.update", params, new TypeReference<AnkiConnectResponse<Note>>() { }).result();
    }

    public List<NoteDeleteItem> deleteNotes(Delete params) {
        log.info("Deleting {} notes", params.ids().size());
        return request("notes.delete", params, new TypeReference<AnkiConnectResponse<Items<NoteDeleteItem>>>() { }).result().items();
    }

    public List<NoteDeleteItem> deleteNotes(List<EntityId> ids) {
        return deleteNotes(Delete.of(ids));
    }

    public ConversionPlan planConversion(PlanConversion params) {
        log.info("Planning note conversion");
        return request("notes.planConversion", params, new TypeReference<AnkiConnectResponse<ConversionPlan>>() { }).result();
    }

    public Count convertNotes(Convert params) {
        log.info("Converting {} notes", params.ids().size());
        return request("notes.convert", params, new TypeReference<AnkiConnectResponse<Count>>() { }).result();
    }

    public IdPage findEmptyNotes(FindEmpty params) {
        log.info("Finding notes by criterion: {}", params.criterion());
        return request("notes.findEmpty", params, new TypeReference<AnkiConnectResponse<IdPage>>() { }).result();
    }

    private <P, R> AnkiConnectResponse<R> request(String method, P params, Class<R> responseType) {
        AnkiConnectResponse<R> response = client.request(method, params, responseType);
        if (response.error() != null) {
            throw new AnkiConnectException(response.error());
        }
        return response;
    }

    private <P, R> AnkiConnectResponse<R> request(String method, P params, TypeReference<AnkiConnectResponse<R>> responseType) {
        AnkiConnectResponse<R> response = client.request(method, params, responseType);
        if (response.error() != null) {
            throw new AnkiConnectException(response.error());
        }
        return response;
    }
}
