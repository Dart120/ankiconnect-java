# <img src="https://imgur.com/ehhdBJl.png" height="32"/> ankiconnect-java

[![Build](https://github.com/Dart120/ankiconnect-java/actions/workflows/maven.yml/badge.svg)](https://github.com/Dart120/ankiconnect-java/actions/workflows/maven.yml)

A Java client for the [AnkiConnect](https://foosoft.net/projects/anki-connect/) v1 API, built on the
JDK `HttpClient` with Jackson for JSON. This is a rewrite of
[caseyscarborough/ankiconnect-java](https://github.com/caseyscarborough/ankiconnect-java) by Casey
Scarborough, targeting the v1 API with a Maven build.

## Requirements

- **Java 25+** and **Maven**
- **Docker** — only for running the integration tests
- **Anki** with the AnkiConnect plugin enabled (tested against Anki 26.05 and AnkiConnect 26.12.7.0)

## Adding the Dependency

The library is not published to a Maven repository yet. Build and install it locally:

```bash
mvn install
```

Then depend on it:

```xml
<dependency>
    <groupId>com.github.dart120</groupId>
    <artifactId>ankiconnect-java</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</dependency>
```

## Coverage

Every public method on the endpoint group classes — obtained via `AnkiConnect`'s accessors
(`anki.notes()`, `anki.decks()`, ...) — maps to one AnkiConnect v1 endpoint. Currently the
`notes.*`, `cards.*`, `noteTypes.*`, `collection.*`, `decks.*`, `tags.*`, `deckPresets.*`,
`scheduling.*`, `reviews.*`, `media.*`, `packages.*`, `statistics.*`, `application.*`,
`browser.*`, `editors.*`, `reviewer.*`, and `advanced.*` groups plus discovery, access, profiles,
and operation tracking are implemented:

| Method              | Endpoint                   |
|---------------------|----------------------------|
| `describe`          | `api.describe`             |
| `execute`           | `api.execute`              |
| `requestPermission` | `access.requestPermission` |
| `listProfiles`      | `profiles.list`            |
| `getActiveProfile`  | `profiles.getActive`       |
| `switchProfile`     | `profiles.switch`          |
| `getOperation`      | `operations.get`           |
| `cancelOperation`   | `operations.cancel`        |
| `createDeck`        | `decks.create`             |
| `deleteDecks`       | `decks.delete`             |
| `getDeck`           | `decks.get`                |
| `getDeckCounts`     | `decks.getCounts`          |
| `listDecks`         | `decks.list`               |
| `updateDeck`        | `decks.update`             |
| `getCard`           | `cards.get`                |
| `getCardsMany`      | `cards.getMany`            |
| `moveCards`         | `cards.move`               |
| `renderCard`        | `cards.render`             |
| `searchCards`       | `cards.search`             |
| `setCardFlags`      | `cards.setFlags`           |
| `setCardsSuspended` | `cards.setSuspended`       |
| `listNoteTypes`     | `noteTypes.list`           |
| `getNoteType`       | `noteTypes.get`            |
| `createNoteType`    | `noteTypes.create`         |
| `updateNoteType`    | `noteTypes.update`         |
| `editNoteTypeStructure` | `noteTypes.editStructure` |
| `getTemplateUsage`  | `noteTypes.getTemplateUsage` |
| `replaceNoteTypeText` | `noteTypes.replaceText` |
| `deleteUnusedNoteTypes` | `noteTypes.deleteUnused` |
| `listDeckPresets`   | `deckPresets.list`         |
| `getDeckPreset`     | `deckPresets.get`          |
| `createDeckPreset`  | `deckPresets.create`       |
| `updateDeckPreset`  | `deckPresets.update`       |
| `assignDeckPreset`  | `deckPresets.assign`       |
| `deleteDeckPreset`  | `deckPresets.delete`       |
| `answerCard`        | `scheduling.answer`        |
| `answerCardsMany`   | `scheduling.answerMany`    |
| `getScheduling`     | `scheduling.get`           |
| `getDueInfo`        | `scheduling.getDue`        |
| `getQueue`          | `scheduling.getQueue`      |
| `predictAnswers`    | `scheduling.predict`       |
| `repositionNewCards`| `scheduling.repositionNewCards` |
| `resetCards`        | `scheduling.reset`         |
| `setDueDates`       | `scheduling.setDueDate`    |
| `listReviews`       | `reviews.list`             |
| `getLatestReviewId` | `reviews.getLatestId`      |
| `listMedia`         | `media.list`               |
| `getMedia`          | `media.get`                |
| `getMediaDirectory` | `media.getDirectory`       |
| `storeMedia`        | `media.store`              |
| `deleteMedia`       | `media.delete`             |
| `exportPackage`     | `packages.export`          |
| `importPackage`     | `packages.import`          |
| `getStatisticsHtml` | `statistics.getHtml`       |
| `getReviewDays`     | `statistics.getReviewDays` |
| `getStatisticsSummary` | `statistics.getSummary` |
| `getTodayStatistics` | `statistics.getToday`    |
| `exitApplication`   | `application.exit`       |
| `importFile`        | `application.importFile` |
| `navigateToView`    | `application.navigate`   |
| `getBrowserSelection` | `browser.getSelection` |
| `openBrowser`       | `browser.open`           |
| `selectInBrowser`   | `browser.select`         |
| `openAddEditor`     | `editors.openAdd`        |
| `openNoteEditor`    | `editors.openNote`       |
| `updateDraft`       | `editors.updateDraft`    |
| `getReviewerState`  | `reviewer.get`           |
| `showQuestion`      | `reviewer.showQuestion`  |
| `showAnswer`        | `reviewer.showAnswer`    |
| `playAudio`         | `reviewer.playAudio`     |
| `startTimer`        | `reviewer.startTimer`    |
| `answerInReviewer`  | `reviewer.answer`        |
| `updateCardScheduling` | `advanced.cards.update` |
| `importReviews`     | `advanced.reviews.import` |
| `getCollection`     | `collection.get`           |
| `syncCollection`    | `collection.sync`          |
| `refreshCollection` | `collection.refresh`       |
| `checkIntegrity`    | `collection.checkIntegrity`|
| `undoCollection`    | `collection.undo`          |
| `listTags`          | `tags.list`                |
| `addTags`           | `tags.add`                 |
| `removeTags`        | `tags.remove`              |
| `replaceTags`       | `tags.replace`             |
| `deleteUnusedTags`  | `tags.deleteUnused`        |
| `createCard`        | `notes.create`             |
| `getNote`           | `notes.get`                |
| `getNotesMany`      | `notes.getMany`            |
| `searchNotes`       | `notes.search`             |
| `validateNote`      | `notes.validate`           |
| `validateNotesMany` | `notes.validateMany`       |
| `createNotesMany`   | `notes.createMany`         |
| `updateNote`        | `notes.update`             |
| `deleteNotes`       | `notes.delete`             |
| `planConversion`    | `notes.planConversion`     |
| `convertNotes`      | `notes.convert`            |
| `findEmptyNotes`    | `notes.findEmpty`          |

Integration tests cover the backend endpoint groups. The GUI-dependent groups (`application`,
`browser`, `editors`, `reviewer`) are unit-tested only: they mutate shared window state, complete
on Qt's event loop, and only behave predictably while a GUI session is active.

`api.execute` and `profiles.switch` run as operations: they return an `OperationHandle` whose
final result is read with `getOperation` or `waitForOperation`:

```java
var handle = anki.api().execute(List.of(Command.of("decks.list")));
var operation = anki.operations().waitForOperation(handle, Duration.ofMinutes(2));
var items = operation.result().get("items"); // BatchResult, as JSON
```

## Usage

### Creating a Client

```java
// Default client pointing at localhost:8765
AnkiConnect anki = new AnkiConnect();

// Custom host and port
AnkiConnect anki = new AnkiConnect("localhost", 8765);

// With an API key
AnkiConnect anki = new AnkiConnect("localhost", 8765, "my-api-key");
```

The endpoint groups are exposed as accessors: `anki.api()`, `anki.access()`, `anki.profiles()`,
`anki.operations()`, `anki.notes()`, `anki.decks()`, `anki.cards()`, `anki.collection()`, and
`anki.tags()`.

### Creating a Note

A note is described by a note type and a deck — referenced by id or by name — plus field values:

```java
NoteCreated created = anki.notes().createCard(Create.defaultCreate(
        new Reference(null, "Basic"),
        new Reference(null, "Default"),
        Map.of("Front", "Bonjour", "Back", "Hello")));

EntityId noteId = created.noteId();
```

### Searching Notes

The query syntax matches the Anki browser; see the
[Anki searching documentation](https://docs.ankiweb.net/searching.html). Results are paginated:

```java
IdPage page = anki.notes().searchNotes("deck:Default");
List<EntityId> ids = page.ids();

// Fetch the next page, if there is one
if (page.nextCursor() != null) {
    IdPage next = anki.notes().searchNotes(new Search("deck:Default", 100, page.nextCursor(), null, null));
}
```

### Getting, Updating, and Deleting Notes

```java
Note note = anki.notes().getNote(new EntityId("1730000000000"));

anki.notes().updateNote(Update.of(
        new EntityId("1730000000000"),
        NotePatch.ofTags(List.of("leech", "french"))));

anki.notes().deleteNotes(List.of(new EntityId("1730000000000")));
```

### Batch Operations

Batch endpoints return one result item per input element. Elements that failed carry their own
error instead of throwing:

```java
List<NoteGetItem> items = anki.notes().getNotesMany(List.of(id1, id2, id3));
for (NoteGetItem item : items) {
    if (item.isError()) {
        System.err.println("note at index " + item.index() + " failed: " + item.error().message());
    } else {
        System.out.println(item.result().fields());
    }
}
```

### Error Handling

Errors work on two levels:

- **Top-level failures** (API errors, transport problems) throw `AnkiConnectException`. When the
  API returned a structured error, `apiError()` exposes its `code`, `message`, and `data`; for
  transport or serialization failures it is `null` and the underlying cause is attached.
- **Per-item failures** in batch calls (`getNotesMany`, `validateNotesMany`, `createNotesMany`,
  `deleteNotes`) are reported in the result items (`isError()` / `error()`) rather than thrown.

```java
try {
    anki.notes().getNote(EntityId.from("123"));
} catch (AnkiConnectException e) {
    ApiError apiError = e.apiError();
    if (apiError != null) {
        System.err.println("Anki API error " + apiError.code() + ": " + apiError.message());
    } else {
        throw e; // the request never reached the API
    }
}
```

## Building and Testing

```bash
mvn clean test   # unit tests
mvn verify       # unit tests + integration tests
```

The integration tests (`*IT`) use Testcontainers to build a headless Anki + AnkiConnect image from
the `Dockerfile` in this repository and run against a throwaway collection. They need a running
Docker daemon.

## Credits

Originally created by Casey Scarborough
([caseyscarborough/ankiconnect-java](https://github.com/caseyscarborough/ankiconnect-java));
rewritten for the AnkiConnect v1 API.