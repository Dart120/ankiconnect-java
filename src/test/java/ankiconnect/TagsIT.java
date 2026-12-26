package ankiconnect;

import ankiconnect.notes.request.Create;
import ankiconnect.notes.response.NoteCreated;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.Reference;
import ankiconnect.tags.request.Replace;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.images.builder.ImageFromDockerfile;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
class TagsIT {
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

    @BeforeAll
    static void setUp() {
        ankiClient = new AnkiConnect(anki.getHost(), anki.getMappedPort(8765));
        TestSupport.awaitCollectionReady(ankiClient);
    }

    @BeforeEach
    void clearNotes() {
        var ids = ankiClient.notes().searchNotes("deck:Default").ids();
        if (!ids.isEmpty()) {
            ankiClient.notes().deleteNotes(ids);
        }
    }

    @Test
    void listsTags() {
        createNote("list-front", List.of("it-list-tag"));
        assertThat(ankiClient.tags().listTags()).contains("it-list-tag");
    }

    @Test
    void addsTags() {
        var note = createNote("add-front", List.of());
        var items = ankiClient.tags().addTags(List.of(note.noteId()), List.of("it-a1", "it-a2"));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();
        assertThat(items.get(0).result().changed()).isTrue();
        assertThat(ankiClient.notes().getNote(note.noteId()).tags()).contains("it-a1", "it-a2");
    }

    @Test
    void removesTags() {
        var note = createNote("remove-front", List.of("it-r1"));
        var items = ankiClient.tags().removeTags(List.of(note.noteId()), List.of("it-r1"));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isFalse();
        assertThat(items.get(0).result().changed()).isTrue();
        assertThat(ankiClient.notes().getNote(note.noteId()).tags()).doesNotContain("it-r1");
    }

    @Test
    void replacesTags() {
        var note = createNote("replace-front", List.of("it-old"));
        var count = ankiClient.tags().replaceTags(Replace.of("it-old", "it-new", List.of(note.noteId())));
        assertThat(count.changedCount()).isEqualTo(1);
        assertThat(ankiClient.notes().getNote(note.noteId()).tags())
                .contains("it-new")
                .doesNotContain("it-old");
    }

    @Test
    void deletesUnusedTags() {
        var note = createNote("unused-front", List.of("it-unused"));
        ankiClient.notes().deleteNotes(List.of(note.noteId()));

        var count = ankiClient.tags().deleteUnusedTags();
        assertThat(count.changedCount()).isGreaterThanOrEqualTo(1);
        assertThat(ankiClient.tags().listTags()).doesNotContain("it-unused");
    }

    @Test
    void addTagsToUnknownNoteReportsItemError() {
        var items = ankiClient.tags().addTags(List.of(new EntityId("999999999")), List.of("it-x"));
        assertThat(items).hasSize(1);
        assertThat(items.get(0).isError()).isTrue();
        assertThat(items.get(0).error()).isNotNull().satisfies(e -> {
            assertThat(e.code()).isEqualTo(1001);
        });
    }

    private NoteCreated createNote(String front, List<String> tags) {
        return ankiClient.notes().createCard(Create.defaultCreate(
                        new Reference(null, "Basic"),
                        new Reference(null, "Default"),
                        Map.of("Front", front, "Back", "back"))
                .withTags(tags));
    }
}