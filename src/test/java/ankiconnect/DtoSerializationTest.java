package ankiconnect;

import ankiconnect.dto.notes.request.Create;
import ankiconnect.dto.notes.request.Get;
import ankiconnect.dto.notes.request.NoteInput;
import ankiconnect.dto.notes.request.Search;
import ankiconnect.dto.notes.response.Note;
import ankiconnect.dto.notes.response.NoteGetItem;
import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.Items;
import ankiconnect.dto.shared.Reference;
import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class DtoSerializationTest {

    private final ObjectMapper mapper = new ObjectMapper();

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
}