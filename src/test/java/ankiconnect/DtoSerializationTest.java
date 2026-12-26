package ankiconnect;

import ankiconnect.application.request.ApplicationView;
import ankiconnect.application.request.ImportFile;
import ankiconnect.application.request.Navigate;
import ankiconnect.application.response.ExitResult;
import ankiconnect.browser.request.Open;
import ankiconnect.browser.request.Select;
import ankiconnect.browser.response.BrowserState;
import ankiconnect.advanced.request.ImportReviews;
import ankiconnect.advanced.request.RawCardPatch;
import ankiconnect.advanced.request.ReviewImport;
import ankiconnect.advanced.request.UpdateCardScheduling;
import ankiconnect.access.response.Permission;
import ankiconnect.access.response.PermissionStatus;
import ankiconnect.api.request.Command;
import ankiconnect.api.request.Execute;
import ankiconnect.api.response.Description;
import ankiconnect.cards.request.GetMany;
import ankiconnect.cards.request.Move;
import ankiconnect.cards.request.Render;
import ankiconnect.cards.request.SetFlags;
import ankiconnect.cards.request.SetSuspended;
import ankiconnect.cards.response.Card;
import ankiconnect.cards.response.CardGetItem;
import ankiconnect.cards.response.RenderedCard;
import ankiconnect.collection.request.Refresh;
import ankiconnect.collection.request.RefreshTarget;
import ankiconnect.collection.request.Sync;
import ankiconnect.collection.response.IntegrityResult;
import ankiconnect.collection.response.SyncResult;
import ankiconnect.collection.response.UndoResult;
import ankiconnect.editors.request.DraftInput;
import ankiconnect.editors.request.DraftMode;
import ankiconnect.editors.request.EditorPatch;
import ankiconnect.editors.request.OpenAdd;
import ankiconnect.editors.request.OpenNote;
import ankiconnect.editors.request.UpdateDraft;
import ankiconnect.editors.response.EditorKind;
import ankiconnect.editors.response.EditorState;
import ankiconnect.editors.response.EditorVariant;
import ankiconnect.deckPresets.request.Assign;
import ankiconnect.deckPresets.response.DeckPreset;
import ankiconnect.deckPresets.response.LeechAction;
import ankiconnect.deckPresets.response.PresetPatch;
import ankiconnect.deckPresets.response.ReviewOrder;
import ankiconnect.decks.request.Delete;
import ankiconnect.decks.request.GetCounts;
import ankiconnect.decks.request.Update;
import ankiconnect.decks.response.DeckCounts;
import ankiconnect.decks.response.DeckDeleteItem;
import ankiconnect.media.request.Collision;
import ankiconnect.media.request.HashAlgorithm;
import ankiconnect.media.request.ListMedia;
import ankiconnect.media.request.MediaSource;
import ankiconnect.media.request.SkipIfHash;
import ankiconnect.media.request.Store;
import ankiconnect.media.response.MediaContent;
import ankiconnect.media.response.MediaDirectory;
import ankiconnect.media.response.MediaStoreStatus;
import ankiconnect.media.response.MediaStored;
import ankiconnect.notes.request.Create;
import ankiconnect.notes.request.Get;
import ankiconnect.notes.request.NoteInput;
import ankiconnect.notes.request.Search;
import ankiconnect.notes.response.Note;
import ankiconnect.notes.response.NoteGetItem;
import ankiconnect.noteTypes.request.DeleteUnused;
import ankiconnect.noteTypes.request.EditStructure;
import ankiconnect.noteTypes.request.NoteTypePatch;
import ankiconnect.noteTypes.request.Patch;
import ankiconnect.noteTypes.request.ReplaceTarget;
import ankiconnect.noteTypes.request.ReplaceText;
import ankiconnect.noteTypes.request.StructureEdit;
import ankiconnect.noteTypes.request.StructureEditOp;
import ankiconnect.noteTypes.response.NoteType;
import ankiconnect.noteTypes.response.NoteTypeField;
import ankiconnect.noteTypes.response.NoteTypeKind;
import ankiconnect.noteTypes.response.NoteTypeTemplate;
import ankiconnect.noteTypes.response.TemplateUsage;
import ankiconnect.operations.response.CancelResult;
import ankiconnect.packages.request.Export;
import ankiconnect.packages.request.Import;
import ankiconnect.packages.response.ExportResult;
import ankiconnect.profiles.request.Switch;
import ankiconnect.profiles.response.Profile;
import ankiconnect.reviewer.request.PlayAudio;
import ankiconnect.reviewer.request.ShowAnswer;
import ankiconnect.reviewer.request.ShowQuestion;
import ankiconnect.reviewer.request.StartTimer;
import ankiconnect.reviewer.response.ReviewerSide;
import ankiconnect.reviewer.response.ReviewerState;
import ankiconnect.reviews.request.GetLatestId;
import ankiconnect.reviews.request.ListReviews;
import ankiconnect.reviews.request.Membership;
import ankiconnect.reviews.response.LatestReviewId;
import ankiconnect.reviews.response.Review;
import ankiconnect.reviews.response.ReviewFactor;
import ankiconnect.reviews.response.ReviewFactorEncoding;
import ankiconnect.reviews.response.ReviewKind;
import ankiconnect.scheduling.request.Answer;
import ankiconnect.scheduling.request.AnswerMany;
import ankiconnect.scheduling.request.GetDue;
import ankiconnect.scheduling.request.GetQueue;
import ankiconnect.scheduling.request.Predict;
import ankiconnect.scheduling.request.RepositionNewCards;
import ankiconnect.scheduling.request.Reset;
import ankiconnect.scheduling.request.SetDueDates;
import ankiconnect.scheduling.response.AnswerResult;
import ankiconnect.scheduling.response.DueInfo;
import ankiconnect.scheduling.response.Prediction;
import ankiconnect.scheduling.response.Predictions;
import ankiconnect.scheduling.response.QueuedCard;
import ankiconnect.scheduling.response.SchedulingQueue;
import ankiconnect.statistics.request.GetHtml;
import ankiconnect.statistics.request.GetSummary;
import ankiconnect.statistics.response.ReviewCount;
import ankiconnect.statistics.response.ReviewDay;
import ankiconnect.statistics.response.StatisticsHtml;
import ankiconnect.statistics.response.StatisticsSummary;
import ankiconnect.shared.Ack;
import ankiconnect.shared.BatchItem;
import ankiconnect.shared.CardQueue;
import ankiconnect.shared.Collection;
import ankiconnect.shared.Due;
import ankiconnect.shared.DueKind;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.EntitySummary;
import ankiconnect.shared.ImportResult;
import ankiconnect.shared.Interval;
import ankiconnect.shared.IntervalUnit;
import ankiconnect.shared.ItemResult;
import ankiconnect.shared.Items;
import ankiconnect.shared.Kind;
import ankiconnect.shared.MemoryState;
import ankiconnect.shared.Operation;
import ankiconnect.shared.OperationHandle;
import ankiconnect.shared.OperationState;
import ankiconnect.shared.Page;
import ankiconnect.shared.Rating;
import ankiconnect.shared.Reference;
import ankiconnect.shared.Scope;
import ankiconnect.shared.Sort;
import ankiconnect.shared.Scheduler;
import ankiconnect.shared.SchedulingState;
import ankiconnect.shared.SchedulingType;
import ankiconnect.shared.SessionId;
import ankiconnect.tags.request.Add;
import ankiconnect.tags.request.Remove;
import ankiconnect.tags.request.Replace;
import ankiconnect.tags.response.TagAddItem;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

class DtoSerializationTest {

    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Test
    void getSerializesIdAndBareSessionString() throws Exception {
        var json = mapper.writeValueAsString(new Get(new EntityId("1"), new SessionId("s")));
        assertThat(json).isEqualTo("{\"id\":\"1\",\"session\":\"s\"}");
    }

    @Test
    void getOmitsNullSession() throws Exception {
        var json = mapper.writeValueAsString(Get.defaultGet(new EntityId("1")));
        assertThat(json).isEqualTo("{\"id\":\"1\"}");
    }

    @Test
    void createSerializesBareSessionString() throws Exception {
        var create = Create.defaultCreate(new Reference(null, "Basic"), new Reference(null, "Default"), Map.of("Front", "x"))
                .withSession(new SessionId("s"));
        var json = mapper.writeValueAsString(create);
        assertThat(json).contains("\"session\":\"s\"");
    }

    @Test
    void noteInputSerializesReferencesAndOmitsUnsetOptional() throws Exception {
        var input = NoteInput.of(new Reference(null, "Basic"), new Reference(null, "Default"), Map.of("Front", "x"));
        var json = mapper.writeValueAsString(input);
        assertThat(json).contains("\"noteType\":{\"name\":\"Basic\"}");
        assertThat(json).contains("\"deck\":{\"name\":\"Default\"}");
        assertThat(json).doesNotContain("rejectEmptyQuestions");
    }

    @Test
    void searchSerializesQueryOnlyWhenOptionalFieldsUnset() throws Exception {
        var json = mapper.writeValueAsString(Search.of("deck:Default"));
        assertThat(json).isEqualTo("{\"query\":\"deck:Default\"}");
    }

    @Test
    void noteGetItemDeserializesResultVariant() throws Exception {
        var json = """
                {"index":0,"result":{"id":"5","noteType":{"id":"1","name":"Basic"},
                "fields":{"Front":"x"},"tags":[],"cardIds":["6"],"modifiedAt":"2026-01-01T00:00:00.000Z"}}""";
        var item = mapper.readValue(json, NoteGetItem.class);
        assertThat(item.isError()).isFalse();
        assertThat(item.index()).isZero();
        assertThat(item.result()).isNotNull().satisfies(n -> {
            assertThat(n.id()).isEqualTo(new EntityId("5"));
            assertThat(n.noteType().name()).isEqualTo("Basic");
        });
        assertThat(item.error()).isNull();
    }

    @Test
    void noteGetItemDeserializesErrorVariant() throws Exception {
        var json = """
                {"index":1,"error":{"code":1001,"message":"notFound"}}""";
        var item = mapper.readValue(json, NoteGetItem.class);
        assertThat(item.isError()).isTrue();
        assertThat(item.index()).isEqualTo(1);
        assertThat(item.result()).isNull();
        assertThat(item.error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
            assertThat(e.message()).isEqualTo("notFound");
        });
    }

    @Test
    void itemsDeserializesMixedVariants() throws Exception {
        var json = """
                {"items":[
                  {"index":0,"result":{"id":"5","noteType":{"id":"1","name":"Basic"},"fields":{},"tags":[],"cardIds":[],"modifiedAt":"2026-01-01T00:00:00.000Z"}},
                  {"index":1,"error":{"code":1,"message":"boom"}}
                ]}""";
        var items = mapper.readValue(json, new TypeReference<Items<NoteGetItem>>() { });
        assertThat(items.items()).hasSize(2);
        assertThat(items.items().get(0).isError()).isFalse();
        assertThat(items.items().get(1).isError()).isTrue();
    }

    @Test
    void responseDeserializesStructuredError() throws Exception {
        var json = """
                {"jsonrpc":"2.0","id":1,"error":{"code":1001,"message":"Note not found.","data":{"type":"notFound"}}}""";
        var response = mapper.readValue(json, new TypeReference<AnkiConnectResponse<Note>>() { });
        assertThat(response.result()).isNull();
        assertThat(response.error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
            assertThat(e.message()).isEqualTo("Note not found.");
            assertThat(e.data()).containsEntry("type", "notFound");
        });
    }

    @Test
    void responseDeserializesSuccessWithoutError() throws Exception {
        var json = """
                {"jsonrpc":"2.0","id":1,"result":{"id":"5","noteType":{"id":"1","name":"Basic"},"fields":{},"tags":[],"cardIds":[],"modifiedAt":"2026-01-01T00:00:00.000Z"}}""";
        var response = mapper.readValue(json, new TypeReference<AnkiConnectResponse<Note>>() { });
        assertThat(response.error()).isNull();
        assertThat(response.result()).isNotNull();
    }

    @Test
    void responseWrapsPlainStringError() throws Exception {
        var json = """
                {"jsonrpc":"2.0","id":1,"error":"legacy failure"}""";
        var response = mapper.readValue(json, new TypeReference<AnkiConnectResponse<Note>>() { });
        assertThat(response.error()).isNotNull();
        assertThat(response.error().message()).isEqualTo("legacy failure");
        assertThat(response.error().code()).isEqualTo(AnkiConnectResponse.UNKNOWN_ERROR_CODE);
    }

    @Test
    void kindAndScopeSerializeToLowercaseWireValues() throws Exception {
        assertThat(mapper.writeValueAsString(Kind.FILTERED)).isEqualTo("\"filtered\"");
        assertThat(mapper.writeValueAsString(Scope.COLLECTIONS)).isEqualTo("\"collection\"");
        assertThat(mapper.readValue("\"normal\"", Kind.class)).isEqualTo(Kind.NORMAL);
        assertThat(mapper.readValue("\"deck\"", Scope.class)).isEqualTo(Scope.DECK);
    }

    @Test
    void executeSerializesCommandsWithAndWithoutParams() throws Exception {
        var json = mapper.writeValueAsString(new Execute(List.of(
                Command.of("decks.list"),
                Command.of("notes.get", Map.of("id", "1")))));
        assertThat(json).isEqualTo(
                "{\"commands\":[{\"method\":\"decks.list\"},{\"method\":\"notes.get\",\"params\":{\"id\":\"1\"}}]}");
    }

    @Test
    void executeRejectsMoreThanMaxCommands() {
        var commands = new ArrayList<Command>();
        for (int i = 0; i <= Execute.MAX_COMMANDS; i++) {
            commands.add(Command.of("decks.list"));
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> new Execute(commands));
    }

    @Test
    void operationHandleDeserializes() throws Exception {
        var json = """
                {"operationId":"op-1","method":"api.execute","session":"s"}""";
        var handle = mapper.readValue(json, OperationHandle.class);
        assertThat(handle.operationId()).isEqualTo("op-1");
        assertThat(handle.method()).isEqualTo("api.execute");
        assertThat(handle.session()).isEqualTo(new SessionId("s"));
    }

    @Test
    void operationDeserializesSucceededVariant() throws Exception {
        var json = """
                {"operationId":"op-1","method":"api.execute","session":"s",
                 "createdAt":"2026-01-01T00:00:00.000Z","updatedAt":"2026-01-01T00:00:01.000Z",
                 "cancellable":false,"progress":null,
                 "state":"succeeded","result":{"items":[{"index":0,"method":"decks.list","result":[]}]}}""";
        var operation = mapper.readValue(json, Operation.class);
        assertThat(operation.isTerminal()).isTrue();
        assertThat(operation.isSucceeded()).isTrue();
        assertThat(operation.state()).isEqualTo(OperationState.SUCCEEDED);
        assertThat(operation.error()).isNull();
        assertThat(operation.result().get("items").get(0).get("method").asText()).isEqualTo("decks.list");
    }

    @Test
    void operationDeserializesPendingVariant() throws Exception {
        var json = """
                {"operationId":"op-1","method":"profiles.switch","session":null,
                 "createdAt":"2026-01-01T00:00:00.000Z","updatedAt":"2026-01-01T00:00:00.000Z",
                 "cancellable":true,"progress":{"completed":0,"total":1,"message":"switching"},
                 "state":"running"}""";
        var operation = mapper.readValue(json, Operation.class);
        assertThat(operation.isTerminal()).isFalse();
        assertThat(operation.isSucceeded()).isFalse();
        assertThat(operation.session()).isNull();
        assertThat(operation.result()).isNull();
        assertThat(operation.error()).isNull();
        assertThat(operation.progress()).isNotNull().satisfies(p -> {
            assertThat(p.completed()).isZero();
            assertThat(p.total()).isEqualTo(1);
            assertThat(p.message()).isEqualTo("switching");
        });
    }

    @Test
    void operationDeserializesFailedVariant() throws Exception {
        var json = """
                {"operationId":"op-1","method":"profiles.switch","session":null,
                 "createdAt":"2026-01-01T00:00:00.000Z","updatedAt":"2026-01-01T00:00:00.000Z",
                 "cancellable":false,"progress":null,
                 "state":"failed","error":{"code":1001,"message":"Profile not found.","data":{"type":"notFound"}}}""";
        var operation = mapper.readValue(json, Operation.class);
        assertThat(operation.isTerminal()).isTrue();
        assertThat(operation.isSucceeded()).isFalse();
        assertThat(operation.result()).isNull();
        assertThat(operation.error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
            assertThat(e.data()).containsEntry("type", "notFound");
        });
    }

    @Test
    void batchItemsDeserializeResultAndErrorVariants() throws Exception {
        var json = """
                {"items":[
                  {"index":0,"method":"decks.list","result":[{"id":"1","name":"Default","kind":"normal","presetId":"1"}]},
                  {"index":1,"method":"notes.get","error":{"code":1001,"message":"Note not found.","data":{"type":"notFound"}}}
                ]}""";
        var result = mapper.readValue(json, new TypeReference<Items<BatchItem>>() { });
        assertThat(result.items()).hasSize(2);
        assertThat(result.items().get(0).isError()).isFalse();
        assertThat(result.items().get(0).index()).isZero();
        assertThat(result.items().get(0).result().isArray()).isTrue();
        assertThat(result.items().get(1).isError()).isTrue();
        assertThat(result.items().get(1).index()).isEqualTo(1);
        assertThat(result.items().get(1).error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
        });
    }

    @Test
    void permissionDeserializesGrantedStatus() throws Exception {
        var json = """
                {"permission":"granted","requireApiKey":true}""";
        var permission = mapper.readValue(json, Permission.class);
        assertThat(permission.permission()).isEqualTo(PermissionStatus.GRANTED);
        assertThat(permission.requireApiKey()).isTrue();
        assertThat(mapper.writeValueAsString(PermissionStatus.DENIED)).isEqualTo("\"denied\"");
    }

    @Test
    void profileDeserializesName() throws Exception {
        var profile = mapper.readValue("""
                {"name":"User 1"}""", Profile.class);
        assertThat(profile.name()).isEqualTo("User 1");
    }

    @Test
    void switchSerializesName() throws Exception {
        var json = mapper.writeValueAsString(new Switch("User 1"));
        assertThat(json).isEqualTo("{\"name\":\"User 1\"}");
    }

    @Test
    void descriptionDeserializesMethodsAndLimits() throws Exception {
        var json = """
                {"apiMajor":1,"ankiVersion":"26.05","schema":{"openapi":"3.1.0"},
                 "methods":[{"name":"notes.get","available":true,"reason":null},
                            {"name":"media.store","available":false,"reason":"unsupported"}],
                 "limits":{"maxRequestBytes":16777216,"maxBatchItems":100,"maxPageSize":1000,
                           "operationRetentionSeconds":3600,"maxActiveOperations":100,
                           "maxRetainedOperations":1000,"maxMediaBytes":67108864}}""";
        var description = mapper.readValue(json, Description.class);
        assertThat(description.apiMajor()).isEqualTo(1);
        assertThat(description.ankiVersion()).isEqualTo("26.05");
        assertThat(description.schema().get("openapi").asText()).isEqualTo("3.1.0");
        assertThat(description.methods()).hasSize(2);
        assertThat(description.methods().get(0).available()).isTrue();
        assertThat(description.methods().get(0).reason()).isNull();
        assertThat(description.methods().get(1).available()).isFalse();
        assertThat(description.methods().get(1).reason()).isEqualTo("unsupported");
        assertThat(description.limits()).isNotNull().satisfies(l -> {
            assertThat(l.maxPageSize()).isEqualTo(1000);
            assertThat(l.maxMediaBytes()).isEqualTo(67108864);
        });
    }

    @Test
    void collectionDeserializesFsrsScheduler() throws Exception {
        var json = """
                {"profile":"User 1","session":"s","scheduler":"fsrs"}""";
        var collection = mapper.readValue(json, Collection.class);
        assertThat(collection.profile()).isEqualTo("User 1");
        assertThat(collection.session()).isEqualTo(new SessionId("s"));
        assertThat(collection.scheduler()).isEqualTo(Scheduler.FSRS);
        assertThat(mapper.writeValueAsString(Scheduler.SM2)).isEqualTo("\"sm2\"");
    }

    @Test
    void collectionRequestsOmitUnsetOptional() throws Exception {
        assertThat(mapper.writeValueAsString(new Sync(null, null))).isEqualTo("{}");
        assertThat(mapper.writeValueAsString(new Sync(true, new SessionId("s"))))
                .isEqualTo("{\"includeMedia\":true,\"session\":\"s\"}");
        assertThat(mapper.writeValueAsString(new Refresh(null, null))).isEqualTo("{}");
        assertThat(mapper.writeValueAsString(new Refresh(RefreshTarget.WINDOWS, null)))
                .isEqualTo("{\"target\":\"windows\"}");
        assertThat(mapper.writeValueAsString(RefreshTarget.CACHES_AND_WINDOWS))
                .isEqualTo("\"cachesAndWindows\"");
    }

    @Test
    void syncResultDeserializes() throws Exception {
        var result = mapper.readValue("""
                {"collectionComplete":true,"mediaComplete":false}""", SyncResult.class);
        assertThat(result.collectionComplete()).isTrue();
        assertThat(result.mediaComplete()).isFalse();
    }

    @Test
    void integrityResultDeserializes() throws Exception {
        var result = mapper.readValue("""
                {"problems":["problem one"],"repaired":true}""", IntegrityResult.class);
        assertThat(result.problems()).containsExactly("problem one");
        assertThat(result.repaired()).isTrue();
    }

    @Test
    void undoResultDeserializes() throws Exception {
        var result = mapper.readValue("""
                {"label":"Add","changed":true}""", UndoResult.class);
        assertThat(result.label()).isEqualTo("Add");
        assertThat(result.changed()).isTrue();
    }

    @Test
    void tagRequestsSerializeSelectors() throws Exception {
        var noteId = new EntityId("1");
        assertThat(mapper.writeValueAsString(Add.of(List.of(noteId), List.of("x"))))
                .isEqualTo("{\"noteIds\":[\"1\"],\"tags\":[\"x\"]}");
        assertThat(mapper.writeValueAsString(Remove.of(List.of(noteId), List.of("x"))))
                .isEqualTo("{\"noteIds\":[\"1\"],\"tags\":[\"x\"]}");
        assertThat(mapper.writeValueAsString(Replace.of("a", "b", List.of(noteId))))
                .isEqualTo("{\"from\":\"a\",\"to\":\"b\",\"noteIds\":[\"1\"]}");
        assertThat(mapper.writeValueAsString(Replace.allNotes("a", "b")))
                .isEqualTo("{\"from\":\"a\",\"to\":\"b\",\"allNotes\":true}");
    }

    @Test
    void replaceRejectsMissingOrAmbiguousSelector() {
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> new Replace("a", "b", null, null, null));
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> new Replace("a", "b", List.of(new EntityId("1")), true, null));
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> new Replace("a", "b", null, false, null));
    }

    @Test
    void tagItemsDeserializeResultAndErrorVariants() throws Exception {
        var json = """
                {"items":[
                  {"index":0,"result":{"changed":true}},
                  {"index":1,"error":{"code":1001,"message":"Note not found.","data":{"type":"notFound"}}}
                ]}""";
        var items = mapper.readValue(json, new TypeReference<Items<TagAddItem>>() { });
        assertThat(items.items()).hasSize(2);
        assertThat(items.items().get(0).isError()).isFalse();
        assertThat(items.items().get(0).result().changed()).isTrue();
        assertThat(items.items().get(1).isError()).isTrue();
        assertThat(items.items().get(1).error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
        });
    }

    @Test
    void deckRequestsSerialize() throws Exception {
        var deck = new Reference(null, "My Deck");
        assertThat(mapper.writeValueAsString(ankiconnect.decks.request.Create.of("My Deck")))
                .isEqualTo("{\"name\":\"My Deck\"}");
        assertThat(mapper.writeValueAsString(new ankiconnect.decks.request.Create("My Deck", new SessionId("s"))))
                .isEqualTo("{\"name\":\"My Deck\",\"session\":\"s\"}");
        assertThat(mapper.writeValueAsString(Delete.of(List.of(deck))))
                .isEqualTo("{\"decks\":[{\"name\":\"My Deck\"}],\"deleteCards\":true}");
        assertThat(mapper.writeValueAsString(ankiconnect.decks.request.Get.of(deck)))
                .isEqualTo("{\"deck\":{\"name\":\"My Deck\"}}");
        assertThat(mapper.writeValueAsString(GetCounts.of(deck)))
                .isEqualTo("{\"deck\":{\"name\":\"My Deck\"}}");
        assertThat(mapper.writeValueAsString(new GetCounts(deck, false, null)))
                .isEqualTo("{\"deck\":{\"name\":\"My Deck\"},\"includeChildren\":false}");
        assertThat(mapper.writeValueAsString(Update.of(deck, "New")))
                .isEqualTo("{\"deck\":{\"name\":\"My Deck\"},\"name\":\"New\"}");
    }

    @Test
    void deckRequestsRejectInvalidInput() {
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> ankiconnect.decks.request.Create.of(""));
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> new Delete(List.of(new Reference(null, "x")), false, null));
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> Update.of(new Reference(null, "x"), ""));
    }

    @Test
    void deckCountsDeserializesNewKeyword() throws Exception {
        var counts = mapper.readValue("""
                {"deckId":"42","new":2,"learning":3,"review":4,"total":9}""", DeckCounts.class);
        assertThat(counts.deckId()).isEqualTo(new EntityId("42"));
        assertThat(counts.newCount()).isEqualTo(2);
        assertThat(counts.learning()).isEqualTo(3);
        assertThat(counts.review()).isEqualTo(4);
        assertThat(counts.total()).isEqualTo(9);
    }

    @Test
    void deckDeleteItemsDeserializeResultAndErrorVariants() throws Exception {
        var json = """
                {"items":[
                  {"index":0,"result":{"changed":true}},
                  {"index":1,"error":{"code":1001,"message":"Deck not found.","data":{"type":"notFound"}}}
                ]}""";
        var items = mapper.readValue(json, new TypeReference<Items<DeckDeleteItem>>() { });
        assertThat(items.items()).hasSize(2);
        assertThat(items.items().get(0).isError()).isFalse();
        assertThat(items.items().get(0).result().changed()).isTrue();
        assertThat(items.items().get(1).isError()).isTrue();
        assertThat(items.items().get(1).error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
        });
    }

    @Test
    void cancelResultDeserializes() throws Exception {
        assertThat(mapper.readValue("{\"requested\":true}", CancelResult.class).requested()).isTrue();
        assertThat(mapper.readValue("{\"requested\":false}", CancelResult.class).requested()).isFalse();
    }

    @Test
    void cardRequestsSerialize() throws Exception {
        var cardId = new EntityId("1700000000001");
        var deck = new Reference(null, "My Deck");
        assertThat(mapper.writeValueAsString(ankiconnect.cards.request.Get.of(cardId)))
                .isEqualTo("{\"id\":\"1700000000001\"}");
        assertThat(mapper.writeValueAsString(GetMany.of(List.of(cardId))))
                .isEqualTo("{\"ids\":[\"1700000000001\"]}");
        assertThat(mapper.writeValueAsString(Move.of(List.of(cardId), deck)))
                .isEqualTo("{\"ids\":[\"1700000000001\"],\"deck\":{\"name\":\"My Deck\"}}");
        assertThat(mapper.writeValueAsString(Render.of(cardId)))
                .isEqualTo("{\"id\":\"1700000000001\"}");
        assertThat(mapper.writeValueAsString(ankiconnect.cards.request.Search.of("deck:Default")))
                .isEqualTo("{\"query\":\"deck:Default\"}");
        assertThat(mapper.writeValueAsString(SetFlags.of(List.of(cardId), 3)))
                .isEqualTo("{\"ids\":[\"1700000000001\"],\"flag\":3}");
        assertThat(mapper.writeValueAsString(SetSuspended.of(List.of(cardId), true)))
                .isEqualTo("{\"ids\":[\"1700000000001\"],\"suspended\":true}");
    }

    @Test
    void cardRequestsRejectInvalidInput() {
        var cardId = new EntityId("1700000000001");
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> SetFlags.of(List.of(cardId), 8));
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> SetFlags.of(List.of(cardId), -1));
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> new Due(DueKind.TIMESTAMP, 1, java.time.Instant.now(), null));
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> new Due(DueKind.POSITION, null, null, null));
    }

    @Test
    void cardDeserializesWithSchedulingState() throws Exception {
        var card = mapper.readValue("""
                {
                  "id": "1700000000001",
                  "noteId": "1700000000000",
                  "deck": {"id": "1", "name": "Default"},
                  "homeDeck": null,
                  "templateIndex": 0,
                  "flags": 2,
                  "modifiedAt": "2026-12-26T10:15:30Z",
                  "scheduling": {
                    "type": "review",
                    "queue": "review",
                    "due": {"kind": "timestamp", "at": "2026-12-27T04:00:00Z"},
                    "intervalDays": 10,
                    "learningIntervalSeconds": null,
                    "remainingSteps": 0,
                    "repetitions": 5,
                    "lapses": 1,
                    "sm2EasePermille": 2500,
                    "fsrsMemory": {"difficulty": 5.5, "stabilityDays": 12.0},
                    "desiredRetention": 0.9
                  }
                }""", Card.class);
        assertThat(card.id()).isEqualTo(new EntityId("1700000000001"));
        assertThat(card.noteId()).isEqualTo(new EntityId("1700000000000"));
        assertThat(card.deck()).isEqualTo(new EntitySummary(new EntityId("1"), "Default"));
        assertThat(card.homeDeck()).isNull();
        assertThat(card.flags()).isEqualTo(2);
        assertThat(card.modifiedAt()).isEqualTo(java.time.Instant.parse("2026-12-26T10:15:30Z"));
        var scheduling = card.scheduling();
        assertThat(scheduling.type()).isEqualTo(SchedulingType.REVIEW);
        assertThat(scheduling.queue()).isEqualTo(CardQueue.REVIEW);
        assertThat(scheduling.due().kind()).isEqualTo(DueKind.TIMESTAMP);
        assertThat(scheduling.due().at()).isEqualTo(java.time.Instant.parse("2026-12-27T04:00:00Z"));
        assertThat(scheduling.sm2EasePermille()).isEqualTo(2500);
        assertThat(scheduling.fsrsMemory()).isNotNull().satisfies(memory -> {
            assertThat(memory.difficulty()).isEqualTo(5.5);
            assertThat(memory.stabilityDays()).isEqualTo(12.0);
        });
        assertThat(scheduling.desiredRetention()).isEqualTo(0.9);
    }

    @Test
    void cardDueDeserializesAllKinds() throws Exception {
        assertThat(mapper.readValue("{\"kind\":\"position\",\"position\":42}", Due.class).position())
                .isEqualTo(42);
        assertThat(mapper.readValue("{\"kind\":\"day\",\"day\":3}", Due.class).day()).isEqualTo(3);
    }

    @Test
    void cardItemsDeserializeResultAndErrorVariants() throws Exception {
        var getJson = """
                {"items":[
                  {"index":0,"result":{"id":"1","noteId":"0","deck":{"name":"Default"},
                    "templateIndex":0,"flags":0,"modifiedAt":"2026-12-26T10:15:30Z",
                    "scheduling":{"type":"new","queue":"new","due":{"kind":"position","position":1},
                      "intervalDays":0,"remainingSteps":0,"repetitions":0,"lapses":0,"sm2EasePermille":0}}},
                  {"index":1,"error":{"code":1001,"message":"Card not found.","data":{"type":"notFound"}}}
                ]}""";
        var getItems = mapper.readValue(getJson, new TypeReference<Items<CardGetItem>>() { });
        assertThat(getItems.items()).hasSize(2);
        assertThat(getItems.items().get(0).isError()).isFalse();
        assertThat(getItems.items().get(0).result().id()).isEqualTo(new EntityId("1"));
        assertThat(getItems.items().get(1).isError()).isTrue();
        assertThat(getItems.items().get(1).error().code()).isEqualTo(1001);

        var ackJson = """
                {"items":[
                  {"index":0,"result":{"changed":true}},
                  {"index":1,"error":{"code":1009,"message":"Invalid state.","data":{"type":"invalidState"}}}
                ]}""";
        var ackItems = mapper.readValue(ackJson, new TypeReference<Items<ItemResult<Ack>>>() { });
        assertThat(ackItems.items().get(0).isError()).isFalse();
        assertThat(ackItems.items().get(0).result().changed()).isTrue();
        assertThat(ackItems.items().get(1).isError()).isTrue();
        assertThat(ackItems.items().get(1).error().code()).isEqualTo(1009);
    }

    @Test
    void renderedCardDeserializes() throws Exception {
        var rendered = mapper.readValue("""
                {"cardId":"1","questionHtml":"<p>Front</p>","answerHtml":"<p>Back</p>","css":"body {}"}""",
                RenderedCard.class);
        assertThat(rendered.cardId()).isEqualTo(new EntityId("1"));
        assertThat(rendered.questionHtml()).isEqualTo("<p>Front</p>");
        assertThat(rendered.answerHtml()).isEqualTo("<p>Back</p>");
        assertThat(rendered.css()).isEqualTo("body {}");
    }

    @Test
    void noteTypeCreateSerializesRequiredOnly() throws Exception {
        var create = ankiconnect.noteTypes.request.Create.of("IT-NoteType",
                List.of(NoteTypeField.of("Front")),
                List.of(NoteTypeTemplate.of("Card 1", "{{#Front}}", "{{#Back}}")));
        var json = mapper.writeValueAsString(create);
        assertThat(json).isEqualTo("""
                {"name":"IT-NoteType","fields":[{"name":"Front"}],\
                "templates":[{"name":"Card 1","questionHtml":"{{#Front}}","answerHtml":"{{#Back}}"}]}""");
    }

    @Test
    void noteTypeCreateSerializesKindAndOptionalFields() throws Exception {
        var create = new ankiconnect.noteTypes.request.Create("IT-Cloze", NoteTypeKind.CLOZE,
                List.of(NoteTypeField.of("Text")),
                List.of(NoteTypeTemplate.of("Cloze", "{{type:cloze}}", "{{#Text}}")),
                "card { border: 1px; }", "Text", null, null, true, null);
        var json = mapper.writeValueAsString(create);
        assertThat(json).contains("\"kind\":\"cloze\"", "\"css\":\"card { border: 1px; }\"",
                "\"sortField\":\"Text\"", "\"latexSvg\":true");
        assertThat(json).doesNotContain("latexHeader", "latexFooter", "session");
    }

    @Test
    void noteTypeDeserializesFullShape() throws Exception {
        var noteType = mapper.readValue("""
                {"name":"Basic","kind":"normal",
                 "fields":[{"name":"Front","fontFamily":"Arial","fontSize":20,"description":"",
                            "sticky":false,"rtl":false,"plainText":false,"collapsed":false,
                            "excludeFromSearch":false}],
                 "templates":[{"name":"Card 1","questionHtml":"<div>{{#Front}}</div>","answerHtml":"<div>{{#Back}}</div>",
                               "deck":{"name":"Default"},"browserFontFamily":"Arial","browserFontSize":20}],
                 "css":".card { }","sortField":"Front","latexHeader":"","latexFooter":"","latexSvg":false,
                 "id":"1","modifiedAt":"2026-01-01T00:00:00.000Z"}""", NoteType.class);
        assertThat(noteType.name()).isEqualTo("Basic");
        assertThat(noteType.kind()).isEqualTo(NoteTypeKind.NORMAL);
        assertThat(noteType.fields()).singleElement().satisfies(f -> {
            assertThat(f.name()).isEqualTo("Front");
            assertThat(f.fontSize()).isEqualTo(20);
        });
        assertThat(noteType.templates()).singleElement().satisfies(t -> {
            assertThat(t.name()).isEqualTo("Card 1");
            assertThat(t.deck().name()).isEqualTo("Default");
        });
        assertThat(noteType.id()).isEqualTo(new EntityId("1"));
        assertThat(noteType.modifiedAt()).isEqualTo(java.time.Instant.parse("2026-01-01T00:00:00Z"));
    }

    @Test
    void noteTypeKindSerializesLowercase() throws Exception {
        assertThat(mapper.writeValueAsString(NoteTypeKind.NORMAL)).isEqualTo("\"normal\"");
        assertThat(mapper.writeValueAsString(NoteTypeKind.CLOZE)).isEqualTo("\"cloze\"");
        assertThat(mapper.readValue("\"cloze\"", NoteTypeKind.class)).isEqualTo(NoteTypeKind.CLOZE);
    }

    @Test
    void structureEditSerializesOpSpecificPayloads() throws Exception {
        var addField = mapper.writeValueAsString(
                StructureEdit.addField(NoteTypeField.of("Back"), 1));
        assertThat(addField).isEqualTo("{\"op\":\"addField\",\"field\":{\"name\":\"Back\"},\"index\":1}");
        var addFieldNoIndex = mapper.writeValueAsString(StructureEdit.addField(NoteTypeField.of("Back")));
        assertThat(addFieldNoIndex).doesNotContain("index");
        var updateField = mapper.writeValueAsString(
                StructureEdit.updateField("Front", Patch.font(null, 24)));
        assertThat(updateField).isEqualTo("{\"op\":\"updateField\",\"name\":\"Front\",\"patch\":{\"fontSize\":24}}");
        var moveField = mapper.writeValueAsString(StructureEdit.moveField("Front", 0));
        assertThat(moveField).isEqualTo("{\"op\":\"moveField\",\"index\":0,\"name\":\"Front\"}");
        var removeTemplate = mapper.writeValueAsString(StructureEdit.removeTemplate("Card 1"));
        assertThat(removeTemplate).isEqualTo("{\"op\":\"removeTemplate\",\"name\":\"Card 1\"}");
    }

    @Test
    void structureEditValidatesPerOpPayload() {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> new StructureEdit(StructureEditOp.ADD_FIELD, null, null, null, null, null));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> new StructureEdit(StructureEditOp.UPDATE_FIELD, null, null, "Front", null, null));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> new StructureEdit(StructureEditOp.MOVE_TEMPLATE, null, null, "Card 1", null, null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new StructureEdit(StructureEditOp.REMOVE_FIELD, null, 0, "Front", null, null));
    }

    @Test
    void patchRequiresAtLeastOnePropertyAndOmitsUnset() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new Patch(null, null, null, null, null, null, null, null, null, null, null,
                        null, null, null, null, null));
        var json = mapper.writeValueAsString(Patch.rename("Back"));
        assertThat(json).isEqualTo("{\"name\":\"Back\"}");
        var font = mapper.writeValueAsString(Patch.font("Times", 18));
        assertThat(font).isEqualTo("{\"fontFamily\":\"Times\",\"fontSize\":18}");
    }

    @Test
    void editStructureValidatesEditsAndNoteType() {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> EditStructure.of(new Reference(null, "Basic"), List.of()));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> EditStructure.of(null,
                        List.of(StructureEdit.removeField("Front"))));
    }

    @Test
    void noteTypeUpdatePatchRequiresAtLeastOneProperty() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new NoteTypePatch(null, null, null, null, null, null));
        var update = ankiconnect.noteTypes.request.Update.of(new Reference(null, "Basic"),
                NoteTypePatch.rename("Renamed"));
        var json = mapper.writeValueAsString(update);
        assertThat(json).isEqualTo("{\"noteType\":{\"name\":\"Basic\"},\"patch\":{\"name\":\"Renamed\"}}");
    }

    @Test
    void replaceTextSerializesSelectorsAndTargets() throws Exception {
        var byNoteTypes = ReplaceText.of("foo", "bar",
                List.of(new Reference(null, "Basic")));
        var json = mapper.writeValueAsString(byNoteTypes);
        assertThat(json).contains("\"noteTypes\":[{\"name\":\"Basic\"}]")
                .doesNotContain("allNoteTypes");
        var all = ReplaceText.allNoteTypes("foo", "");
        assertThat(mapper.writeValueAsString(all)).contains("\"allNoteTypes\":true", "\"replace\":\"\"");
        var targeted = byNoteTypes.withTargets(List.of(ReplaceTarget.QUESTION, ReplaceTarget.CSS));
        assertThat(mapper.writeValueAsString(targeted)).contains("\"targets\":[\"question\",\"css\"]");
    }

    @Test
    void replaceTextValidatesSelector() {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new ReplaceText("foo", "bar",
                        List.of(new Reference(null, "Basic")), true, null, null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new ReplaceText("foo", "bar",
                        null, null, null, null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new ReplaceText("foo", "bar",
                        null, false, null, null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ReplaceText.of("", "bar",
                        List.of(new Reference(null, "Basic"))));
    }

    @Test
    void deleteUnusedSerializesNoteTypeReferences() throws Exception {
        var json = mapper.writeValueAsString(
                DeleteUnused.of(List.of(new Reference(null, "Basic"))));
        assertThat(json).isEqualTo("{\"noteTypes\":[{\"name\":\"Basic\"}]}");
    }

    @Test
    void templateUsageDeserializes() throws Exception {
        var usage = mapper.readValue("""
                [{"templateName":"Card 1","questionFields":["Front"],"answerFields":["Back","Front"]}]""",
                new TypeReference<List<TemplateUsage>>() { }).get(0);
        assertThat(usage.templateName()).isEqualTo("Card 1");
        assertThat(usage.questionFields()).containsExactly("Front");
        assertThat(usage.answerFields()).containsExactly("Back", "Front");
    }

    @Test
    void itemResultDeserializesVariants() throws Exception {
        var json = """
                {"items":[
                  {"index":0,"result":{"changed":true}},
                  {"index":1,"error":{"code":1001,"message":"notFound"}}
                ]}""";
        var items = mapper.readValue(json, new TypeReference<Items<ItemResult<Ack>>>() { });
        assertThat(items.items()).hasSize(2);
        assertThat(items.items().get(0).isError()).isFalse();
        assertThat(items.items().get(0).result().changed()).isTrue();
        assertThat(items.items().get(1).isError()).isTrue();
        assertThat(items.items().get(1).error().code()).isEqualTo(1001);
    }

    @Test
    void deckPresetDeserializes() throws Exception {
        var preset = mapper.readValue("""
                {"id":"7","name":"IT-Preset",
                 "settings":{"newPerDay":25,"reviewOrder":"dayThenDeck","buryNew":true,"learnStepsMinutes":[1,10]},
                 "modifiedAt":"2026-01-01T00:00:00.000Z"}""", DeckPreset.class);
        assertThat(preset.id()).isEqualTo(new EntityId("7"));
        assertThat(preset.name()).isEqualTo("IT-Preset");
        assertThat(preset.settings().newPerDay()).isEqualTo(25);
        assertThat(preset.settings().reviewOrder()).isEqualTo(ReviewOrder.DAY_THEN_DECK);
        assertThat(preset.settings().buryNew()).isTrue();
        assertThat(preset.settings().learnStepsMinutes()).containsExactly(1.0, 10.0);
        assertThat(preset.modifiedAt()).isEqualTo(java.time.Instant.parse("2026-01-01T00:00:00Z"));
    }

    @Test
    void presetPatchRequiresAtLeastOneSetting() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new PresetPatch(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
        var json = mapper.writeValueAsString(new PresetPatch(null, null, null, null, null, 20, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
        assertThat(json).isEqualTo("{\"newPerDay\":20}");
    }

    @Test
    void deckPresetCreateSerializes() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ankiconnect.deckPresets.request.Create.of(""));
        var json = mapper.writeValueAsString(ankiconnect.deckPresets.request.Create.of(
                "IT-Preset", new Reference(null, "Default")));
        assertThat(json).isEqualTo("{\"name\":\"IT-Preset\",\"cloneFrom\":{\"name\":\"Default\"}}");
    }

    @Test
    void deckPresetUpdateRequiresNameOrSettings() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ankiconnect.deckPresets.request.Update.of(new Reference(null, "Default")));
        var update = new ankiconnect.deckPresets.request.Update(
                new Reference(null, "Default"), "Renamed", null, null, null);
        var json = mapper.writeValueAsString(update);
        assertThat(json).isEqualTo("{\"preset\":{\"name\":\"Default\"},\"name\":\"Renamed\"}");
    }

    @Test
    void deckPresetAssignAndDeleteSerialize() throws Exception {
        var assign = Assign.of(List.of(new Reference(null, "Default")), new Reference(null, "IT-Preset"));
        assertThat(mapper.writeValueAsString(assign))
                .isEqualTo("{\"decks\":[{\"name\":\"Default\"}],\"preset\":{\"name\":\"IT-Preset\"}}");
        var delete = ankiconnect.deckPresets.request.Delete.of(new Reference(null, "IT-Preset"),
                new Reference(null, "Default"));
        assertThat(mapper.writeValueAsString(delete))
                .isEqualTo("{\"preset\":{\"name\":\"IT-Preset\"},\"replacement\":{\"name\":\"Default\"}}");
    }

    @Test
    void presetEnumsSerializeLowercase() throws Exception {
        assertThat(mapper.writeValueAsString(ReviewOrder.DAY_THEN_DECK)).isEqualTo("\"dayThenDeck\"");
        assertThat(mapper.readValue("\"tagOnly\"", LeechAction.class)).isEqualTo(LeechAction.TAG_ONLY);
    }

    @Test
    void ratingAndIntervalSerialize() throws Exception {
        assertThat(mapper.writeValueAsString(Rating.HARD)).isEqualTo("\"hard\"");
        assertThat(mapper.readValue("\"easy\"", Rating.class)).isEqualTo(Rating.EASY);
        var interval = mapper.writeValueAsString(new Interval(7, IntervalUnit.DAYS));
        assertThat(interval).isEqualTo("{\"value\":7,\"unit\":\"days\"}");
        assertThat(mapper.readValue(interval, Interval.class))
                .isEqualTo(new Interval(7, IntervalUnit.DAYS));
    }

    @Test
    void importResultDeserializes() throws Exception {
        assertThat(mapper.readValue("{\"completed\":true}", ImportResult.class).completed()).isTrue();
        assertThat(mapper.readValue("{\"completed\":false}", ImportResult.class).completed()).isFalse();
    }

    @Test
    void answerSerializesWithoutNulls() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new Answer(new EntityId("1"), Rating.GOOD, "", null, null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Answer.of(new EntityId("1"), Rating.GOOD, "token").withElapsedMs(-1));
        var json = mapper.writeValueAsString(Answer.of(new EntityId("1"), Rating.GOOD, "token"));
        assertThat(json).isEqualTo("{\"cardId\":\"1\",\"rating\":\"good\",\"stateToken\":\"token\"}");
        var many = mapper.writeValueAsString(AnswerMany.of(List.of(Answer.of(new EntityId("1"), Rating.GOOD, "t"))));
        assertThat(many).startsWith("{\"answers\":[");
    }

    @Test
    void answerResultDeserializesVariants() throws Exception {
        var withReview = mapper.readValue("""
                {"cardId":"5","reviewId":"9",
                 "scheduling":{"type":"review","queue":"review","due":{"kind":"day","day":3},
                  "intervalDays":10,"remainingSteps":0,"repetitions":2,"lapses":0,
                  "sm2EasePermille":2500}}""", AnswerResult.class);
        assertThat(withReview.cardId()).isEqualTo(new EntityId("5"));
        assertThat(withReview.reviewId()).isEqualTo(new EntityId("9"));
        assertThat(withReview.scheduling().type()).isEqualTo(SchedulingType.REVIEW);
        assertThat(withReview.scheduling().intervalDays()).isEqualTo(10);

        var withoutReview = mapper.readValue("""
                {"cardId":"5","reviewId":null,
                 "scheduling":{"type":"new","queue":"new","due":{"kind":"position","position":0},
                  "intervalDays":0,"remainingSteps":0,"repetitions":0,"lapses":0,
                  "sm2EasePermille":0}}""", AnswerResult.class);
        assertThat(withoutReview.reviewId()).isNull();
    }

    @Test
    void dueInfoDeserializes() throws Exception {
        var info = mapper.readValue("""
                {"cardId":"5","dueNow":true,"available":true,"learnAhead":false}""", DueInfo.class);
        assertThat(info.cardId()).isEqualTo(new EntityId("5"));
        assertThat(info.dueNow()).isTrue();
        assertThat(info.learnAhead()).isFalse();
    }

    @Test
    void schedulingQueueDeserializes() throws Exception {
        var queue = mapper.readValue("""
                {"cards":[{"cardId":"5","queue":"new"},{"cardId":"6","queue":"review"}],
                 "newCount":1,"learningCount":0,"reviewCount":1}""", SchedulingQueue.class);
        assertThat(queue.cards()).hasSize(2);
        assertThat(queue.cards().get(0).queue()).isEqualTo(CardQueue.NEW);
        assertThat(queue.cards().get(1)).isEqualTo(new QueuedCard(new EntityId("6"), CardQueue.REVIEW));
        assertThat(queue.newCount()).isEqualTo(1);
        assertThat(queue.reviewCount()).isEqualTo(1);
    }

    @Test
    void predictionsDeserializes() throws Exception {
        var predictions = mapper.readValue("""
                {"cardId":"5","source":"scheduler","stateToken":"tok",
                 "answers":[{"rating":"again","label":"Again","interval":null},
                  {"rating":"good","label":"Good","interval":{"value":1,"unit":"days"}}]}""",
                Predictions.class);
        assertThat(predictions.source()).isEqualTo("scheduler");
        assertThat(predictions.stateToken()).isEqualTo("tok");
        assertThat(predictions.answers()).hasSize(2);
        assertThat(predictions.answers().get(0).interval()).isNull();
        assertThat(predictions.answers().get(1).interval()).isEqualTo(new Interval(1, IntervalUnit.DAYS));
        assertThat(predictions.answers().get(0).rating()).isEqualTo(Rating.AGAIN);
    }

    @Test
    void schedulingRequestValidations() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> GetQueue.of(0));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> RepositionNewCards.of(List.of(), 0));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Reset.of(List.of()));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> SetDueDates.of(List.of(new EntityId("1")), ""));
        var json = mapper.writeValueAsString(GetQueue.of(50));
        assertThat(json).isEqualTo("{\"fetchLimit\":50}");
        var reposition = mapper.writeValueAsString(RepositionNewCards.of(List.of(new EntityId("1")), 0));
        assertThat(reposition).isEqualTo("{\"cardIds\":[\"1\"],\"startingFrom\":0}");
    }

    @Test
    void reviewDeserializes() throws Exception {
        var review = mapper.readValue("""
                {"id":"7","cardId":"5","answeredAt":"2026-01-02T03:04:05.000Z","rating":"good",
                 "interval":{"value":10,"unit":"days"},"previousInterval":{"value":1,"unit":"days"},
                 "factor":{"encoding":"legacySm2EasePermille","value":2500},
                 "elapsedMs":5200,"kind":"review","syncSequence":42}""", Review.class);
        assertThat(review.id()).isEqualTo(new EntityId("7"));
        assertThat(review.answeredAt()).isEqualTo(java.time.Instant.parse("2026-01-02T03:04:05Z"));
        assertThat(review.rating()).isEqualTo(Rating.GOOD);
        assertThat(review.interval()).isEqualTo(new Interval(10, IntervalUnit.DAYS));
        assertThat(review.factor()).isEqualTo(
                new ReviewFactor(ReviewFactorEncoding.LEGACY_SM2_EASE_PERMILLE, 2500));
        assertThat(review.kind()).isEqualTo(ReviewKind.REVIEW);
        assertThat(review.syncSequence()).isEqualTo(42);
    }

    @Test
    void reviewPageDeserializesVariants() throws Exception {
        var page = mapper.readValue("""
                {"items":[{"id":"7","cardId":"5","answeredAt":"2026-01-02T03:04:05.000Z","rating":null,
                 "interval":{"value":0,"unit":"seconds"},"previousInterval":{"value":0,"unit":"seconds"},
                 "factor":{"encoding":"unknown","value":0},"elapsedMs":0,"kind":"learning","syncSequence":-1}],
                 "nextCursor":null}""", new TypeReference<Page<Review>>() { });
        assertThat(page.items()).hasSize(1);
        assertThat(page.items().get(0).rating()).isNull();
        assertThat(page.items().get(0).kind()).isEqualTo(ReviewKind.LEARNING);
        assertThat(page.items().get(0).syncSequence()).isEqualTo(-1);
        assertThat(page.nextCursor()).isNull();
    }

    @Test
    void latestReviewIdDeserializes() throws Exception {
        assertThat(mapper.readValue("{\"id\":\"7\"}", LatestReviewId.class).id())
                .isEqualTo(new EntityId("7"));
        assertThat(mapper.readValue("{\"id\":null}", LatestReviewId.class).id()).isNull();
    }

    @Test
    void reviewRequestSelectorValidation() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new ListReviews(List.of(new EntityId("1")), new Reference(null, "Default"),
                        null, null, null, null, null, null, null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new GetLatestId(List.of(new EntityId("1")), new Reference(null, "Default"),
                        null, null));
        var json = mapper.writeValueAsString(ListReviews.ofDeck(new Reference(null, "Default")).withLimit(500));
        assertThat(json).isEqualTo("{\"deck\":{\"name\":\"Default\"},\"limit\":500}");
        var membership = mapper.writeValueAsString(Membership.HOME);
        assertThat(membership).isEqualTo("\"home\"");
    }

    @Test
    void mediaSourceRequiresExactlyOneSource() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new MediaSource("data", "path", null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new MediaSource(null, null, null));
        assertThat(mapper.writeValueAsString(MediaSource.fromBase64("aGk=")))
                .isEqualTo("{\"data\":\"aGk=\"}");
        assertThat(mapper.writeValueAsString(MediaSource.fromPath("/tmp/f.png")))
                .isEqualTo("{\"path\":\"/tmp/f.png\"}");
        assertThat(mapper.writeValueAsString(MediaSource.fromUrl("https://example.com/f.png")))
                .isEqualTo("{\"url\":\"https://example.com/f.png\"}");
    }

    @Test
    void mediaStoreSerializesAndValidatesFilename() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Store.of("../evil.png", MediaSource.fromBase64("aGk=")));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Store.of("sub/dir.png", MediaSource.fromBase64("aGk=")));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Store.of(".", MediaSource.fromBase64("aGk=")));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Store.of("..", MediaSource.fromBase64("aGk=")));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Store.of("back\\slash.png", MediaSource.fromBase64("aGk=")));

        var store = Store.of("card.png", MediaSource.fromBase64("aGk="))
                .withCollision(Collision.REPLACE)
                .withSkipIfHash(new SkipIfHash(HashAlgorithm.SHA256, "abc123"));
        var json = mapper.writeValueAsString(store);
        assertThat(json).isEqualTo("{\"filename\":\"card.png\",\"source\":{\"data\":\"aGk=\"},"
                + "\"collision\":\"replace\",\"skipIfHash\":{\"algorithm\":\"sha256\",\"digest\":\"abc123\"}}");
    }

    @Test
    void mediaFilenameRequestsValidateNames() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ankiconnect.media.request.Get.of(""));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ankiconnect.media.request.Delete.of("a/b"));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ListMedia.of("bad\\pattern"));
        assertThat(mapper.writeValueAsString(ListMedia.of("card*")))
                .isEqualTo("{\"pattern\":\"card*\"}");
        assertThat(mapper.writeValueAsString(ListMedia.of())).isEqualTo("{}");
    }

    @Test
    void mediaStoredDeserializesVariants() throws Exception {
        var stored = mapper.readValue("""
                {"filename":"card.png","status":"stored","sha256":"d28d2954ff97ac68052c4beff8c84ad0"}""",
                MediaStored.class);
        assertThat(stored.filename()).isEqualTo("card.png");
        assertThat(stored.status()).isEqualTo(MediaStoreStatus.STORED);

        var skipped = mapper.readValue("""
                {"filename":null,"status":"skipped","sha256":"d28d2954ff97ac68052c4beff8c84ad0"}""",
                MediaStored.class);
        assertThat(skipped.filename()).isNull();
        assertThat(skipped.status()).isEqualTo(MediaStoreStatus.SKIPPED);
    }

    @Test
    void mediaContentAndDirectoryDeserialize() throws Exception {
        var content = mapper.readValue("{\"filename\":\"card.png\",\"data\":\"aGk=\"}", MediaContent.class);
        assertThat(content.data()).isEqualTo("aGk=");
        var directory = mapper.readValue("{\"path\":\"/data/collection.media\"}", MediaDirectory.class);
        assertThat(directory.path()).isEqualTo("/data/collection.media");
    }

    @Test
    void packageRequestsSerializeAndValidate() throws Exception {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> Export.of(null, "/tmp/f.apkg"));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Import.of(""));
        var export = mapper.writeValueAsString(
                Export.of(new Reference(null, "Default"), "/tmp/f.apkg").withIncludeScheduling(true));
        assertThat(export).isEqualTo("{\"deck\":{\"name\":\"Default\"},\"path\":\"/tmp/f.apkg\","
                + "\"includeScheduling\":true}");
        assertThat(mapper.writeValueAsString(Import.of("/tmp/f.apkg")))
                .isEqualTo("{\"path\":\"/tmp/f.apkg\"}");
    }

    @Test
    void exportResultDeserializes() throws Exception {
        var result = mapper.readValue("{\"path\":\"/tmp/f.apkg\"}", ExportResult.class);
        assertThat(result.path()).isEqualTo("/tmp/f.apkg");
    }

    @Test
    void reviewDayAndSummaryDeserialize() throws Exception {
        var day = mapper.readValue("{\"day\":\"2026-01-02\",\"count\":7}", ReviewDay.class);
        assertThat(day.day()).isEqualTo(java.time.LocalDate.of(2026, 1, 2));
        assertThat(day.count()).isEqualTo(7);

        var summary = mapper.readValue("""
                {"cardCount":3,"noteCount":2,"reviewCount":10,"reviewTimeMs":54000,
                 "newCount":1,"learningCount":1,"reviewCardCount":1,"suspendedCount":0}""",
                StatisticsSummary.class);
        assertThat(summary.cardCount()).isEqualTo(3);
        assertThat(summary.reviewTimeMs()).isEqualTo(54000L);
        assertThat(summary.suspendedCount()).isZero();
    }

    @Test
    void reviewCountDeserializes() throws Exception {
        var withDayNumber = mapper.readValue("""
                {"count":5,"day":"2026-01-02","dayNumber":19462,"nextDayAt":"2026-01-03T04:00:00.000Z"}""",
                ReviewCount.class);
        assertThat(withDayNumber.count()).isEqualTo(5);
        assertThat(withDayNumber.day()).isEqualTo(java.time.LocalDate.of(2026, 1, 2));
        assertThat(withDayNumber.dayNumber()).isEqualTo(19462);
        assertThat(withDayNumber.nextDayAt()).isEqualTo(java.time.Instant.parse("2026-01-03T04:00:00Z"));

        var withoutDayNumber = mapper.readValue("""
                {"count":0,"day":"2026-01-02","nextDayAt":"2026-01-03T04:00:00.000Z"}""",
                ReviewCount.class);
        assertThat(withoutDayNumber.dayNumber()).isNull();
    }

    @Test
    void statisticsHtmlDeserializes() throws Exception {
        var html = mapper.readValue("{\"html\":\"<p>report</p>\",\"format\":\"legacyReport\"}",
                StatisticsHtml.class);
        assertThat(html.html()).isEqualTo("<p>report</p>");
        assertThat(html.format()).isEqualTo("legacyReport");
    }

    @Test
    void statisticsRequestsSerialize() throws Exception {
        assertThat(mapper.writeValueAsString(GetHtml.of())).isEqualTo("{}");
        assertThat(mapper.writeValueAsString(GetHtml.of(new Reference(null, "Default"))))
                .isEqualTo("{\"deck\":{\"name\":\"Default\"}}");
        assertThat(mapper.writeValueAsString(GetSummary.of(new Reference("5", null))))
                .isEqualTo("{\"deck\":{\"id\":\"5\"}}");
    }

    @Test
    void navigateValidatesDeckRequirements() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Navigate.deckOverview(null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> Navigate.review(null));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> new Navigate(null, null, null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new Navigate(ApplicationView.DECK_BROWSER, new Reference(null, "Default"), null));

        assertThat(mapper.writeValueAsString(Navigate.deckBrowser()))
                .isEqualTo("{\"view\":\"deckBrowser\"}");
        assertThat(mapper.writeValueAsString(Navigate.deckOverview(new Reference(null, "Default"))))
                .isEqualTo("{\"view\":\"deckOverview\",\"deck\":{\"name\":\"Default\"}}");
        assertThat(mapper.writeValueAsString(Navigate.review(new Reference("5", null))))
                .isEqualTo("{\"view\":\"review\",\"deck\":{\"id\":\"5\"}}");
    }

    @Test
    void importFileSerializesPathOrOmitsIt() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ImportFile.of(""));
        assertThat(mapper.writeValueAsString(ImportFile.of("/tmp/f.apkg")))
                .isEqualTo("{\"path\":\"/tmp/f.apkg\"}");
        assertThat(mapper.writeValueAsString(ImportFile.interactive())).isEqualTo("{}");
    }

    @Test
    void exitResultDeserializes() throws Exception {
        assertThat(mapper.readValue("{\"accepted\":true}", ExitResult.class).accepted()).isTrue();
    }

    @Test
    void browserRequestsValidateAndSerialize() throws Exception {
        assertThat(mapper.writeValueAsString(Open.of()))
                .isEqualTo("{}");
        assertThat(mapper.writeValueAsString(Open.of("deck:Current").withSort(Sort.ascending("noteId"))))
                .isEqualTo("{\"query\":\"deck:Current\",\"sort\":{\"column\":\"noteId\",\"direction\":\"ascending\"}}");
        assertThat(mapper.writeValueAsString(Select.cards(List.of(new EntityId("1")))))
                .isEqualTo("{\"cardIds\":[\"1\"]}");
        assertThat(mapper.writeValueAsString(Select.notes(List.of(new EntityId("2")))))
                .isEqualTo("{\"noteIds\":[\"2\"]}");
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(() ->
                new Select(List.of(new EntityId("1")), List.of(new EntityId("2")), null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(() ->
                new Select(null, null, null));
    }

    @Test
    void browserStateDeserializes() throws Exception {
        var state = mapper.readValue("""
                {"open":true,"selectedNoteIds":["7"],"selectedCardIds":["8"]}""",
                BrowserState.class);
        assertThat(state.open()).isTrue();
        assertThat(state.selectedNoteIds()).containsExactly(new EntityId("7"));
        assertThat(state.selectedCardIds()).containsExactly(new EntityId("8"));
    }

    @Test
    void draftInputRequiresNoteTypeAndDeck() throws Exception {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> DraftInput.of(null, new Reference(null, "Default")));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> DraftInput.of(new Reference(null, "Basic"), null));
        var draft = DraftInput.of(new Reference(null, "Basic"), new Reference(null, "Default"))
                .withFields(Map.of("Front", "text"))
                .withTags(List.of("tag1"));
        assertThat(mapper.writeValueAsString(draft))
                .isEqualTo("{\"noteType\":{\"name\":\"Basic\"},\"deck\":{\"name\":\"Default\"},"
                        + "\"fields\":{\"Front\":\"text\"},\"tags\":[\"tag1\"]}");
    }

    @Test
    void editorPatchRequiresAtLeastOneProperty() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new EditorPatch(null, null, null, null, null));
        assertThat(mapper.writeValueAsString(EditorPatch.ofDeck(new Reference(null, "Default"))))
                .isEqualTo("{\"deck\":{\"name\":\"Default\"}}");
        assertThat(mapper.writeValueAsString(EditorPatch.ofNoteType(new Reference(null, "Basic"))))
                .isEqualTo("{\"noteType\":{\"name\":\"Basic\"}}");
        assertThat(mapper.writeValueAsString(EditorPatch.ofFields(Map.of("Front", "f"))))
                .isEqualTo("{\"fields\":{\"Front\":\"f\"}}");
        assertThat(mapper.writeValueAsString(EditorPatch.ofTags(List.of("t"))))
                .isEqualTo("{\"tags\":[\"t\"]}");
    }

    @Test
    void updateDraftValidatesAndSerializes() throws Exception {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> UpdateDraft.of(null, EditorPatch.ofTags(List.of("t"))));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> UpdateDraft.of("ed-1", null));
        var update = UpdateDraft.of("ed-1", EditorPatch.ofTags(List.of("t"))).withMode(DraftMode.APPEND);
        assertThat(mapper.writeValueAsString(update))
                .isEqualTo("{\"editorId\":\"ed-1\",\"patch\":{\"tags\":[\"t\"]},\"mode\":\"append\"}");
        assertThat(mapper.writeValueAsString(OpenAdd.of())).isEqualTo("{}");
        assertThat(mapper.writeValueAsString(OpenNote.of(new EntityId("9"))))
                .isEqualTo("{\"noteId\":\"9\"}");
    }

    @Test
    void editorStateDeserializes() throws Exception {
        var state = mapper.readValue("""
                {"id":"ed-1","kind":"add","variant":"svelte","noteId":null,
                 "deck":{"id":"5","name":"Default"},"noteType":{"id":"1","name":"Basic"},
                 "fields":{"Front":"f"},"tags":["t"],"dirty":false,"session":null}""",
                EditorState.class);
        assertThat(state.id()).isEqualTo("ed-1");
        assertThat(state.kind()).isEqualTo(EditorKind.ADD);
        assertThat(state.variant()).isEqualTo(EditorVariant.SVELTE);
        assertThat(state.noteId()).isNull();
        assertThat(state.deck()).isEqualTo(new EntitySummary(new EntityId("5"), "Default"));
        assertThat(state.noteType()).isEqualTo(new EntitySummary(new EntityId("1"), "Basic"));
        assertThat(state.fields()).containsEntry("Front", "f");
        assertThat(state.dirty()).isFalse();
        assertThat(state.session()).isNull();
    }

    @Test
    void reviewerRequestsValidateStateToken() throws Exception {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> ShowQuestion.of(null));
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> ShowQuestion.of(""));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> ShowAnswer.of(null));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> PlayAudio.of(null));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> StartTimer.of(null));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> ankiconnect.reviewer.request.Answer.of(null, Rating.GOOD));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> ankiconnect.reviewer.request.Answer.of("tok", null));
        assertThat(mapper.writeValueAsString(ShowQuestion.of("tok")))
                .isEqualTo("{\"stateToken\":\"tok\"}");
        assertThat(mapper.writeValueAsString(ankiconnect.reviewer.request.Answer.of("tok", Rating.GOOD)))
                .isEqualTo("{\"stateToken\":\"tok\",\"rating\":\"good\"}");
    }

    @Test
    void reviewerStateDeserializes() throws Exception {
        var active = mapper.readValue("""
                {"active":true,
                 "card":{"id":"1","noteId":"0","deck":{"name":"Default"},"homeDeck":null,
                   "templateIndex":0,"flags":0,"modifiedAt":"2026-12-26T10:15:30Z",
                   "scheduling":{"type":"new","queue":"new","due":{"kind":"position","position":1},
                     "intervalDays":0,"remainingSteps":0,"repetitions":0,"lapses":0,"sm2EasePermille":0}},
                 "rendered":{"cardId":"1","questionHtml":"<p>Front</p>","answerHtml":"<p>Back</p>","css":"body {}"},
                 "side":"question","stateToken":"tok",
                 "answers":[{"rating":"good","label":"4d","interval":{"value":4,"unit":"days"}}],
                 "source":"reviewer"}""",
                ReviewerState.class);
        assertThat(active.active()).isTrue();
        assertThat(active.card().id()).isEqualTo(new EntityId("1"));
        assertThat(active.rendered().cardId()).isEqualTo(new EntityId("1"));
        assertThat(active.side()).isEqualTo(ReviewerSide.QUESTION);
        assertThat(active.stateToken()).isEqualTo("tok");
        assertThat(active.answers()).hasSize(1);
        assertThat(active.answers().get(0).rating()).isEqualTo(Rating.GOOD);
        assertThat(active.source()).isEqualTo("reviewer");

        var inactive = mapper.readValue("""
                {"active":false,"card":null,"rendered":null,"side":"none","stateToken":null,
                 "answers":[],"source":"reviewer"}""",
                ReviewerState.class);
        assertThat(inactive.active()).isFalse();
        assertThat(inactive.card()).isNull();
        assertThat(inactive.side()).isEqualTo(ReviewerSide.NONE);
        assertThat(inactive.stateToken()).isNull();
        assertThat(inactive.answers()).isEmpty();
    }

    @Test
    void rawCardPatchRequiresAtLeastOneProperty() throws Exception {
        assertThatExceptionOfType(IllegalStateException.class).isThrownBy(
                () -> new RawCardPatch(null, null, null, null, null, null, null));
        assertThat(mapper.writeValueAsString(new RawCardPatch(5, null, null, null, null, null, null)))
                .isEqualTo("{\"intervalDays\":5}");
        assertThat(mapper.writeValueAsString(new RawCardPatch(null, null, null, null, null,
                new MemoryState(5.0, 10.0), null)))
                .isEqualTo("{\"fsrsMemory\":{\"difficulty\":5.0,\"stabilityDays\":10.0}}");
        assertThat(mapper.writeValueAsString(new RawCardPatch(null, null, null, null, null, null,
                "{\"x\":1}")))
                .isEqualTo("{\"customData\":\"{\\\"x\\\":1}\"}");
    }

    @Test
    void updateCardSchedulingValidatesAndSerializes() throws Exception {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> UpdateCardScheduling.of(null, new RawCardPatch(1, null, null, null, null, null, null)));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> UpdateCardScheduling.of(new EntityId("1"), null));
        var request = UpdateCardScheduling.of(new EntityId("1"),
                new RawCardPatch(5, null, null, null, null, null, null));
        assertThat(mapper.writeValueAsString(request))
                .isEqualTo("{\"cardId\":\"1\",\"patch\":{\"intervalDays\":5}}");
    }

    @Test
    void reviewImportValidatesAndSerializes() throws Exception {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> new ReviewImport(null, new EntityId("2"), null,
                        new Interval(4, IntervalUnit.DAYS), new Interval(1, IntervalUnit.DAYS),
                        new ReviewFactor(ReviewFactorEncoding.LEGACY_SM2_EASE_PERMILLE, 2500),
                        5000, ReviewKind.REVIEW));
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> new ReviewImport(new EntityId("1"), null, null,
                        new Interval(4, IntervalUnit.DAYS), new Interval(1, IntervalUnit.DAYS),
                        new ReviewFactor(ReviewFactorEncoding.LEGACY_SM2_EASE_PERMILLE, 2500),
                        5000, ReviewKind.REVIEW));
        var review = new ReviewImport(new EntityId("1"), new EntityId("2"), null,
                new Interval(4, IntervalUnit.DAYS), new Interval(1, IntervalUnit.DAYS),
                new ReviewFactor(ReviewFactorEncoding.LEGACY_SM2_EASE_PERMILLE, 2500),
                5000, ReviewKind.REVIEW);
        assertThat(mapper.writeValueAsString(review))
                .isEqualTo("{\"id\":\"1\",\"cardId\":\"2\",\"rating\":null,"
                        + "\"interval\":{\"value\":4,\"unit\":\"days\"},"
                        + "\"previousInterval\":{\"value\":1,\"unit\":\"days\"},"
                        + "\"factor\":{\"encoding\":\"legacySm2EasePermille\",\"value\":2500},"
                        + "\"elapsedMs\":5000,\"kind\":\"review\"}");
    }

    @Test
    void importReviewsValidatesAndSerializes() throws Exception {
        assertThatExceptionOfType(NullPointerException.class).isThrownBy(
                () -> ImportReviews.of(null));
        var review = new ReviewImport(new EntityId("1"), new EntityId("2"), Rating.GOOD,
                new Interval(4, IntervalUnit.DAYS), new Interval(1, IntervalUnit.DAYS),
                new ReviewFactor(ReviewFactorEncoding.FSRS_NORMALIZED_DIFFICULTY, 5),
                5000, ReviewKind.REVIEW);
        assertThat(mapper.writeValueAsString(ImportReviews.of(List.of(review))))
                .startsWith("{\"reviews\":[{\"id\":\"1\",\"cardId\":\"2\",\"rating\":\"good\"");
    }
}
