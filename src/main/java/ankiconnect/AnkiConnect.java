package ankiconnect;

import ankiconnect.access.Access;
import ankiconnect.advanced.Advanced;
import ankiconnect.api.Api;
import ankiconnect.application.Application;
import ankiconnect.browser.Browser;
import ankiconnect.cards.Cards;
import ankiconnect.collection.Collection;
import ankiconnect.deckPresets.DeckPresets;
import ankiconnect.decks.Decks;
import ankiconnect.editors.Editors;
import ankiconnect.media.Media;
import ankiconnect.noteTypes.NoteTypes;
import ankiconnect.notes.Notes;
import ankiconnect.operations.Operations;
import ankiconnect.packages.Packages;
import ankiconnect.profiles.Profiles;
import ankiconnect.reviewer.Reviewer;
import ankiconnect.reviews.Reviews;
import ankiconnect.scheduling.Scheduling;
import ankiconnect.shared.ApiError;
import ankiconnect.statistics.Statistics;
import ankiconnect.tags.Tags;

/**
 * Java client for the <a href="https://foosoft.net/projects/anki-connect/">AnkiConnect</a> v1 API.
 *
 * <p>The endpoint groups are exposed as record components: {@link #api()}, {@link #access()},
 * {@link #profiles()}, {@link #operations()}, {@link #notes()}, {@link #decks()},
 * {@link #cards()}, {@link #collection()}, {@link #tags()}, {@link #noteTypes()},
 * {@link #deckPresets()}, {@link #scheduling()}, {@link #reviews()}, {@link #media()},
 * {@link #packages()}, {@link #statistics()}, {@link #application()}, {@link #browser()},
 * {@link #editors()}, {@link #reviewer()}, and {@link #advanced()}. For example
 * {@code client.notes().createCard(...)} calls {@code notes.create}. Requests are sent as
 * JSON-RPC 2.0 envelopes over HTTP to {@code /api/v1} on the AnkiConnect host.</p>
 *
 * <p>Error handling works on two levels:</p>
 * <ul>
 *   <li>Top-level API errors (and transport failures) throw {@link AnkiConnectException}, which
 *       carries the structured {@link ApiError} when the API returned one.</li>
 *   <li>Batch endpoints return one result item per input element; failed elements carry their own
 *       {@link ApiError} instead of throwing.</li>
 * </ul>
 *
 * <p>Implemented: the {@code notes.*}, {@code cards.*}, {@code collection.*},
 * {@code decks.*}, {@code tags.*}, {@code noteTypes.*}, {@code deckPresets.*},
 * {@code scheduling.*}, {@code reviews.*}, {@code media.*}, {@code packages.*},
 * {@code statistics.*}, {@code application.*}, {@code browser.*}, {@code editors.*},
 * {@code reviewer.*}, and {@code advanced.*} endpoint groups, plus {@code api.describe},
 * {@code api.execute}, {@code access.requestPermission}, the {@code profiles.*} endpoints, and
 * {@code operations.get} / {@code operations.cancel} for tracking operation-based methods.</p>
 *
 * @param api the {@code api.*} endpoints (describe, execute)
 * @param access the {@code access.*} endpoints (requestPermission)
 * @param profiles the {@code profiles.*} endpoints (list, getActive, switch)
 * @param operations the {@code operations.*} endpoints (get, cancel, waitForOperation)
 * @param notes the {@code notes.*} endpoints
 * @param decks the {@code decks.*} endpoints
 * @param cards the {@code cards.*} endpoints (get, getMany, move, render, search, setFlags,
 *              setSuspended)
 * @param collection the {@code collection.*} endpoints (get, sync, refresh, checkIntegrity, undo)
 * @param tags the {@code tags.*} endpoints
 * @param noteTypes the {@code noteTypes.*} endpoints
 * @param deckPresets the {@code deckPresets.*} endpoints (list, get, create, update, assign,
 *              delete)
 * @param scheduling the {@code scheduling.*} endpoints (answer, answerMany, get, getDue,
 *              getQueue, predict, repositionNewCards, reset, setDueDate)
 * @param reviews the {@code reviews.*} endpoints (list, getLatestId)
 * @param media the {@code media.*} endpoints (list, get, getDirectory, store, delete)
 * @param packages the {@code packages.*} endpoints (export, import)
 * @param statistics the {@code statistics.*} endpoints (getHtml, getReviewDays, getSummary,
 *              getToday)
 * @param application the {@code application.*} endpoints (exit, importFile, navigate)
 * @param browser the {@code browser.*} endpoints (getSelection, open, select)
 * @param editors the {@code editors.*} endpoints (openAdd, openNote, updateDraft)
 * @param reviewer the {@code reviewer.*} endpoints (get, showQuestion, showAnswer, playAudio,
 *              startTimer, answer)
 * @param advanced the {@code advanced.*} endpoints (cards.update, reviews.import)
 */
public record AnkiConnect(Api api,
                          Access access,
                          Profiles profiles,
                          Operations operations,
                          Notes notes,
                          Decks decks,
                          Cards cards,
                          Collection collection,
                          Tags tags,
                          NoteTypes noteTypes,
                          DeckPresets deckPresets,
                          Scheduling scheduling,
                          Reviews reviews,
                          Media media,
                          Packages packages,
                          Statistics statistics,
                          Application application,
                          Browser browser,
                          Editors editors,
                          Reviewer reviewer,
                          Advanced advanced) {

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
        this(new Api(client), new Access(client), new Profiles(client), new Operations(client),
                new Notes(client), new Decks(client), new Cards(client), new Collection(client),
                new Tags(client), new NoteTypes(client), new DeckPresets(client),
                new Scheduling(client), new Reviews(client), new Media(client),
                new Packages(client), new Statistics(client), new Application(client),
                new Browser(client), new Editors(client), new Reviewer(client),
                new Advanced(client));
    }
}