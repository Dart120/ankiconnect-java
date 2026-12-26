package ankiconnect;

import ankiconnect.notes.request.Create;
import ankiconnect.notes.request.CreateMany;
import ankiconnect.notes.request.FindEmpty;
import ankiconnect.notes.request.NoteInput;
import ankiconnect.notes.request.NotePatch;
import ankiconnect.notes.request.Update;
import ankiconnect.notes.request.Validate;
import ankiconnect.notes.request.ValidateMany;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.IdPage;
import ankiconnect.shared.Reference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.images.builder.ImageFromDockerfile;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@Testcontainers
class NotesIT {
    @Container
    static GenericContainer<?> anki = ankiContainer()
            .withExposedPorts(8765)
            .waitingFor(Wait.forHttp("/").forStatusCode(200))
            .withStartupTimeout(Duration.ofMinutes(10));

    private static GenericContainer<?> ankiContainer() {
        String prebuiltImage = System.getProperty("ankiconnect.test.image");
        if (prebuiltImage != null) {
            return new GenericContainer<>(DockerImageName.parse(prebuiltImage));
        }
        return new GenericContainer<>(new ImageFromDockerfile("ankiconnect-java-test", false)
                .withDockerfile(Path.of("./Dockerfile")));
    }

    static AnkiConnect ankiClient;
    static HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    static ObjectMapper mapper = new ObjectMapper();
    String TEST_NOTE_TYPE = "Basic";
    String TEST_DECK_NAME = "Default";
    String TEST_FIELD_1_NAME = "Front";
    String TEST_FIELD_2_NAME = "Back";
    String TEST_FIELD_1_VALUE = "thing1";
    String TEST_FIELD_2_VALUE = "thing2";
    static BiFunction<String, String, String> JSON_RPC_ENVELOPE = (params, method) -> """
            {
              "jsonrpc": "2.0",
              "id": 1,
              "method": \"""" + method + """
              \",
              "params": """ + params + """
            }
            """;


    @BeforeAll
    static void setUp() {
        ankiClient = new AnkiConnect(anki.getHost(),anki.getMappedPort(8765));
        TestSupport.awaitCollectionReady(ankiClient);
    }

    @BeforeEach
    @AfterEach
    void clearNotes() throws IOException, InterruptedException {
        var ids = getAllCards();
        request("notes.delete", mapper.writeValueAsString(ids), IdPage.class);
    }

    @Test
    void createsCard() throws InterruptedException, IOException {
        var params = Create.defaultCreate(new Reference(null, TEST_NOTE_TYPE),
                new Reference(null, TEST_DECK_NAME), Map.of(TEST_FIELD_1_NAME, TEST_FIELD_1_VALUE, TEST_FIELD_2_NAME, TEST_FIELD_2_VALUE));
        var note = ankiClient.notes().createCard(params);
        assertThat(note).isNotNull().satisfies(n -> {
            assertThat(n.noteId()).isNotNull();
            assertThat(n.cardIds()).isNotEmpty();
        });
    }

    @Test
    void getsCreatedNote() throws InterruptedException, IOException {
        var params = Create.defaultCreate(new Reference(null, TEST_NOTE_TYPE),
                new Reference(null, TEST_DECK_NAME), Map.of(TEST_FIELD_1_NAME, TEST_FIELD_1_VALUE, TEST_FIELD_2_NAME, TEST_FIELD_2_VALUE));
        var created = ankiClient.notes().createCard(params);

        var note = ankiClient.notes().getNote(created.noteId());
        assertThat(note).isNotNull().satisfies(n -> {
            assertThat(n.id()).isEqualTo(created.noteId());
            assertThat(n.noteType().name()).isEqualTo(TEST_NOTE_TYPE);
            assertThat(n.fields())
                    .containsEntry(TEST_FIELD_1_NAME, TEST_FIELD_1_VALUE)
                    .containsEntry(TEST_FIELD_2_NAME, TEST_FIELD_2_VALUE);
            assertThat(n.cardIds()).isNotEmpty();
            assertThat(n.modifiedAt()).isNotNull();
        });
    }

    @Test
    void getUnknownNoteThrows() {
        assertThatExceptionOfType(AnkiConnectException.class)
                .isThrownBy(() -> ankiClient.notes().getNote(new EntityId("999999999")))
                .satisfies(e -> {
                    assertThat(e.apiError()).isNotNull();
                    assertThat(e.apiError().message()).isNotBlank();
                });
    }

    @Test
    void getsManyCreatedNotes() throws InterruptedException, IOException {
        var id1 = ankiClient.notes().createCard(defaultParams("Front1")).noteId();
        var id2 = ankiClient.notes().createCard(defaultParams("Front2")).noteId();

        var items = ankiClient.notes().getNotesMany(List.of(id1, id2));
        assertThat(items).hasSize(2).allSatisfy(item -> {
            assertThat(item.isError()).isFalse();
            assertThat(item.result().id()).isIn(id1, id2);
        });
    }

    @Test
    void searchesNotes() throws InterruptedException, IOException {
        var created = ankiClient.notes().createCard(defaultParams(TEST_FIELD_1_VALUE));
        var page = ankiClient.notes().searchNotes("deck:" + TEST_DECK_NAME);
        assertThat(page.ids()).contains(created.noteId());
    }

    @Test
    void validatesNote() {
        var input = NoteInput.of(new Reference(null, TEST_NOTE_TYPE),
                new Reference(null, TEST_DECK_NAME),
                Map.of(TEST_FIELD_1_NAME, "cat", TEST_FIELD_2_NAME, "dog"));
        var validation = ankiClient.notes().validateNote(Validate.of(input));
        assertThat(validation.valid()).isTrue();
        assertThat(validation.issues()).isEmpty();
    }

    @Test
    void validatesManyNotes() {
        var notes = List.of(
                NoteInput.of(new Reference(null, TEST_NOTE_TYPE), new Reference(null, TEST_DECK_NAME), Map.of("Front", "a", "Back", "b")),
                NoteInput.of(new Reference(null, TEST_NOTE_TYPE), new Reference(null, TEST_DECK_NAME), Map.of("Front", "c", "Back", "d")));
        var items = ankiClient.notes().validateNotesMany(ValidateMany.of(notes));
        assertThat(items).hasSize(2).allSatisfy(item -> {
            assertThat(item.isError()).isFalse();
            assertThat(item.result().valid()).isTrue();
        });
    }

    @Test
    void createsManyNotes() {
        var notes = List.of(
                NoteInput.of(new Reference(null, TEST_NOTE_TYPE), new Reference(null, TEST_DECK_NAME), Map.of("Front", "a1", "Back", "b")),
                NoteInput.of(new Reference(null, TEST_NOTE_TYPE), new Reference(null, TEST_DECK_NAME), Map.of("Front", "a2", "Back", "b")));
        var items = ankiClient.notes().createNotesMany(CreateMany.of(notes));
        assertThat(items).hasSize(2).allSatisfy(item -> {
            assertThat(item.isError()).isFalse();
            assertThat(item.result().noteId()).isNotNull();
            assertThat(item.result().cardIds()).isNotEmpty();
        });
    }

    @Test
    void updatesNote() throws InterruptedException, IOException {
        var created = ankiClient.notes().createCard(defaultParams(TEST_FIELD_1_VALUE));
        var updated = ankiClient.notes().updateNote(Update.of(created.noteId(), NotePatch.ofFields(Map.of(TEST_FIELD_2_NAME, "updated"))));
        assertThat(updated.fields()).containsEntry(TEST_FIELD_2_NAME, "updated");
    }

    @Test
    void deletesNote() throws InterruptedException, IOException {
        var created = ankiClient.notes().createCard(defaultParams(TEST_FIELD_1_VALUE));
        var items = ankiClient.notes().deleteNotes(List.of(created.noteId()));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();
        assertThat(items.get(0).result().changed()).isTrue();
        assertThatExceptionOfType(AnkiConnectException.class)
                .isThrownBy(() -> ankiClient.notes().getNote(created.noteId()));
    }

    @Test
    void findsEmptyNotes() {
        var page = ankiClient.notes().findEmptyNotes(FindEmpty.of("noCards"));
        assertThat(page).isNotNull();
        assertThat(page.ids()).isNotNull();
    }

    private Create defaultParams(String front) {
        return Create.defaultCreate(new Reference(null, TEST_NOTE_TYPE),
                new Reference(null, TEST_DECK_NAME),
                Map.of(TEST_FIELD_1_NAME, front, TEST_FIELD_2_NAME, TEST_FIELD_2_VALUE));
    }

    private static <R> AnkiConnectResponse<R> request(String method, String params, Class<R> responseType) throws IOException, InterruptedException {
        var body = JSON_RPC_ENVELOPE.apply(params, method);

        var request = HttpRequest.newBuilder(URI.create("http://" + anki.getHost() + ":" + anki.getMappedPort(8765) + "/api/v1"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        var response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        var type = mapper.getTypeFactory().constructParametricType(AnkiConnectResponse.class, responseType);
        return mapper.readValue(response.body(), type);
    }

    private IdPage getAllCards() throws IOException, InterruptedException {
        var response = request("notes.search", "{ \"query\": \"deck:Default\"}", IdPage.class);
        return response.result();
    }
}