package ankiconnect;

import ankiconnect.noteTypes.request.DeleteUnused;
import ankiconnect.noteTypes.request.EditStructure;
import ankiconnect.noteTypes.request.Get;
import ankiconnect.noteTypes.request.NoteTypePatch;
import ankiconnect.noteTypes.request.Patch;
import ankiconnect.noteTypes.request.ReplaceTarget;
import ankiconnect.noteTypes.request.ReplaceText;
import ankiconnect.noteTypes.request.StructureEdit;
import ankiconnect.noteTypes.request.Update;
import ankiconnect.noteTypes.response.NoteTypeField;
import ankiconnect.noteTypes.response.NoteTypeKind;
import ankiconnect.noteTypes.response.NoteTypeTemplate;
import ankiconnect.notes.request.Create;
import ankiconnect.shared.Deck;
import ankiconnect.shared.EntitySummary;
import ankiconnect.shared.Reference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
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
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@Testcontainers
class NoteTypesIT {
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

    @AfterEach
    void deleteTestNoteTypes() {
        // Decks first: deleting a deck removes its notes, freeing their note types
        for (Deck deck : ankiClient.decks().listDecks()) {
            if (deck.name().startsWith("IT-Deck")) {
                ankiClient.decks().deleteDecks(List.of(new Reference(null, deck.name())));
            }
        }
        for (EntitySummary noteType : ankiClient.noteTypes().listNoteTypes()) {
            if (noteType.name().startsWith("IT-NoteType")) {
                ankiClient.noteTypes().deleteUnusedNoteTypes(
                        DeleteUnused.of(List.of(new Reference(null, noteType.name()))));
            }
        }
    }

    private ankiconnect.noteTypes.request.Create itNoteType(String name, List<NoteTypeField> fields,
                                                            List<NoteTypeTemplate> templates) {
        return ankiconnect.noteTypes.request.Create.of(name, fields, templates);
    }

    private void createITNoteType(String name) {
        ankiClient.noteTypes().createNoteType(itNoteType(name,
                List.of(NoteTypeField.of("Front"), NoteTypeField.of("Back")),
                List.of(NoteTypeTemplate.of("Card 1", "{{Front}}", "{{Back}}"))));
    }

    @Test
    void listsNoteTypesInNameOrder() {
        createITNoteType("IT-NoteType-List");
        var names = ankiClient.noteTypes().listNoteTypes().stream()
                .map(EntitySummary::name)
                .toList();
        assertThat(names).contains("Basic", "IT-NoteType-List")
                .isEqualTo(names.stream().sorted(String.CASE_INSENSITIVE_ORDER).toList());
    }

    @Test
    void createsGetsAndUpdatesNoteType() {
        var created = ankiClient.noteTypes().createNoteType(itNoteType("IT-NoteType-CRUD",
                List.of(NoteTypeField.of("Front"), NoteTypeField.of("Back")),
                List.of(NoteTypeTemplate.of("Card 1", "{{Front}}", "{{Back}}"))));
        assertThat(created.id()).isNotNull();
        assertThat(created.name()).isEqualTo("IT-NoteType-CRUD");
        assertThat(created.kind()).isEqualTo(NoteTypeKind.NORMAL);
        assertThat(created.fields()).extracting(NoteTypeField::name)
                .containsExactly("Front", "Back");
        assertThat(created.templates()).extracting(NoteTypeTemplate::name)
                .containsExactly("Card 1");
        assertThat(created.modifiedAt()).isNotNull();

        var byName = ankiClient.noteTypes().getNoteType(new Reference(null, "IT-NoteType-CRUD"));
        assertThat(byName.id()).isEqualTo(created.id());

        var updated = ankiClient.noteTypes().updateNoteType(Update.of(
                new Reference(null, "IT-NoteType-CRUD"),
                new NoteTypePatch(null, "card { color: blue; }", null, null, null, null)));
        assertThat(updated.css()).isEqualTo("card { color: blue; }");

        var renamed = ankiClient.noteTypes().updateNoteType(Update.of(
                new Reference(null, "IT-NoteType-CRUD"), NoteTypePatch.rename("IT-NoteType-CRUD2")));
        assertThat(renamed.name()).isEqualTo("IT-NoteType-CRUD2");
    }

    @Test
    void createsClozeNoteType() {
        var created = ankiClient.noteTypes().createNoteType(
                new ankiconnect.noteTypes.request.Create("IT-NoteType-Cloze", NoteTypeKind.CLOZE,
                        List.of(NoteTypeField.of("Text")),
                        List.of(NoteTypeTemplate.of("Cloze", "{{cloze:Text}}", "{{cloze:Text}}")),
                        null, null, null, null, null, null));
        assertThat(created.kind()).isEqualTo(NoteTypeKind.CLOZE);
        assertThat(created.templates()).extracting(NoteTypeTemplate::name).containsExactly("Cloze");
    }

    @Test
    void createRejectsDuplicateFieldNames() {
        // Anki compares field names NFC-normalized and case-insensitively
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.noteTypes().createNoteType(itNoteType("IT-NoteType-Dup",
                        List.of(NoteTypeField.of("Front"), NoteTypeField.of("front")),
                        List.of(NoteTypeTemplate.of("Card 1", "{{Front}}", "{{Back}}")))))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1002));
    }

    @Test
    void getTemplateUsageReportsReferencedFields() {
        createITNoteType("IT-NoteType-Usage");
        var usage = ankiClient.noteTypes().getTemplateUsage(
                Get.of(new Reference(null, "IT-NoteType-Usage")));
        assertThat(usage).singleElement().satisfies(u -> {
            assertThat(u.templateName()).isEqualTo("Card 1");
            assertThat(u.questionFields()).containsExactly("Front");
            assertThat(u.answerFields()).containsExactly("Back");
        });
    }

    @Test
    void editStructureAppliesOrderedEdits() {
        createITNoteType("IT-NoteType-Edit");
        var edited = ankiClient.noteTypes().editNoteTypeStructure(EditStructure.of(
                new Reference(null, "IT-NoteType-Edit"),
                List.of(
                        StructureEdit.addField(NoteTypeField.of("Extra")),
                        StructureEdit.moveField("Extra", 0),
                        StructureEdit.updateField("Front", Patch.font(null, 24)),
                        StructureEdit.addTemplate(NoteTypeTemplate.of("Card 2", "{{Extra}}", "{{Extra}}")),
                        StructureEdit.updateTemplate("Card 2", Patch.answerHtml("<div>changed</div>")),
                        StructureEdit.moveTemplate("Card 2", 0))));
        assertThat(edited.fields()).extracting(NoteTypeField::name)
                .containsExactly("Extra", "Front", "Back");
        assertThat(edited.fields().get(1).fontSize()).isEqualTo(24);
        assertThat(edited.templates()).extracting(NoteTypeTemplate::name)
                .containsExactly("Card 2", "Card 1");
        assertThat(edited.templates().get(0).answerHtml()).isEqualTo("<div>changed</div>");

        var trimmed = ankiClient.noteTypes().editNoteTypeStructure(EditStructure.of(
                new Reference(null, "IT-NoteType-Edit"),
                List.of(
                        StructureEdit.removeTemplate("Card 2"),
                        StructureEdit.removeField("Extra"))));
        assertThat(trimmed.fields()).extracting(NoteTypeField::name)
                .containsExactly("Front", "Back");
        assertThat(trimmed.templates()).extracting(NoteTypeTemplate::name)
                .containsExactly("Card 1");
    }

    @Test
    void editStructureRejectsRemovingLastField() {
        ankiClient.noteTypes().createNoteType(itNoteType("IT-NoteType-LastField",
                List.of(NoteTypeField.of("Only")),
                List.of(NoteTypeTemplate.of("Card 1", "{{Only}}", "{{Only}}"))));
        assertThatExceptionOfType(AnkiConnectException.class).isThrownBy(() ->
                ankiClient.noteTypes().editNoteTypeStructure(EditStructure.of(
                        new Reference(null, "IT-NoteType-LastField"),
                        List.of(StructureEdit.removeField("Only")))))
                .satisfies(e -> assertThat(e.apiError().code()).isEqualTo(1002));
    }

    @Test
    void replaceTextChangesSelectedTypesAndTargets() {
        ankiClient.noteTypes().createNoteType(
                new ankiconnect.noteTypes.request.Create("IT-NoteType-Replace", null,
                        List.of(NoteTypeField.of("Front"), NoteTypeField.of("Back")),
                        List.of(new NoteTypeTemplate("Card 1", "<div>PLACEHOLDER_Q {{Front}}</div>",
                                "<div>PLACEHOLDER_A {{Back}}</div>", null, null, null, null, null)),
                        null, null, null, null, null, null));
        var ref = new Reference(null, "IT-NoteType-Replace");

        // The answer target does not match the question placeholder
        var answerOnly = ankiClient.noteTypes().replaceNoteTypeText(
                ReplaceText.of("PLACEHOLDER_Q", "REPLACED", List.of(ref))
                        .withTargets(List.of(ReplaceTarget.ANSWER)));
        assertThat(answerOnly.changedCount()).isZero();

        var question = ankiClient.noteTypes().replaceNoteTypeText(
                ReplaceText.of("PLACEHOLDER_Q", "REPLACED", List.of(ref))
                        .withTargets(List.of(ReplaceTarget.QUESTION)));
        assertThat(question.changedCount()).isEqualTo(1);
        assertThat(ankiClient.noteTypes().getNoteType(ref).templates().get(0).questionHtml())
                .contains("REPLACED");

        // The count counts changed note types; a unique token matches only this type
        var all = ankiClient.noteTypes().replaceNoteTypeText(
                ReplaceText.allNoteTypes("PLACEHOLDER_A", "REPLACED_A"));
        assertThat(all.changedCount()).isEqualTo(1);
    }

    @Test
    void deleteUnusedOnlyDeletesUnusedTypes() {
        ankiClient.decks().createDeck("IT-Deck-NoteTypeUsed");
        createITNoteType("IT-NoteType-Used");
        createITNoteType("IT-NoteType-Free");
        ankiClient.notes().createCard(Create.defaultCreate(
                new Reference(null, "IT-NoteType-Used"),
                new Reference(null, "IT-Deck-NoteTypeUsed"),
                Map.of("Front", "f", "Back", "b")));

        var items = ankiClient.noteTypes().deleteUnusedNoteTypes(DeleteUnused.of(List.of(
                new Reference(null, "IT-NoteType-Used"),
                new Reference(null, "IT-NoteType-Free"))));
        assertThat(items).hasSize(2);
        // The in-use type comes back as an error item, not a changed=false result
        assertThat(items.get(0).isError()).isTrue();
        assertThat(items.get(0).error().code()).isEqualTo(1008);
        assertThat(items.get(1).isError()).isFalse();
        assertThat(items.get(1).result().changed()).isTrue();
        assertThat(ankiClient.noteTypes().listNoteTypes())
                .extracting(EntitySummary::name)
                .contains("IT-NoteType-Used")
                .doesNotContain("IT-NoteType-Free");

        // The used type is deletable once its cards are gone
        ankiClient.decks().deleteDecks(List.of(new Reference(null, "IT-Deck-NoteTypeUsed")));
        var afterDeckDelete = ankiClient.noteTypes().deleteUnusedNoteTypes(
                DeleteUnused.of(List.of(new Reference(null, "IT-NoteType-Used"))));
        assertThat(afterDeckDelete.get(0).result().changed()).isTrue();
    }
}