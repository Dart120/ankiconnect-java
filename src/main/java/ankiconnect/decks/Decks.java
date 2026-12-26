package ankiconnect.decks;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.decks.request.Create;
import ankiconnect.decks.request.Delete;
import ankiconnect.decks.request.Get;
import ankiconnect.decks.request.GetCounts;
import ankiconnect.decks.request.Update;
import ankiconnect.decks.response.DeckCounts;
import ankiconnect.decks.response.DeckDeleteItem;
import ankiconnect.shared.Deck;
import ankiconnect.shared.Items;
import ankiconnect.shared.Reference;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * The {@code decks.*} endpoint group; obtain it via {@link AnkiConnect#decks()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #listDecks()} calls {@code decks.list}.</p>
 */
public class Decks extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Decks.class);

    public Decks(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Creates a normal deck, returning the existing deck for an exact existing name
     * ({@code decks.create}).
     *
     * @param params the deck name and an optional session
     * @return the created or existing deck
     * @throws AnkiConnectException if the API returns an error
     */
    public Deck createDeck(Create params) {
        log.info("Creating deck {}", params.name());
        return request("decks.create", params, Deck.class).result();
    }

    /**
     * Convenience overload of {@link #createDeck(Create)} for a bare deck name.
     *
     * @return the created or existing deck
     * @throws AnkiConnectException if the API returns an error
     */
    public Deck createDeck(String name) {
        return createDeck(Create.of(name));
    }

    /**
     * Deletes decks and their cards with explicit acknowledgement ({@code decks.delete}).
     *
     * <p>Items correspond to the input decks by index; a failed deletion carries an error (see
     * {@link DeckDeleteItem#isError()}). Includes native child-deck deletion and removal of
     * resulting cardless notes.</p>
     *
     * @param params the decks to delete, the acknowledgement flag, and an optional session
     * @return one item per input deck
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<DeckDeleteItem> deleteDecks(Delete params) {
        log.info("Deleting {} decks", params.decks().size());
        return request("decks.delete", params, new TypeReference<AnkiConnectResponse<Items<DeckDeleteItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #deleteDecks(Delete)} for bare deck references.
     *
     * @return one item per input deck
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<DeckDeleteItem> deleteDecks(List<Reference> decks) {
        return deleteDecks(Delete.of(decks));
    }

    /**
     * Resolves a deck without creating it or falling back to Default ({@code decks.get}).
     *
     * @param params the deck reference and an optional session
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public Deck getDeck(Get params) {
        log.info("Getting deck");
        return request("decks.get", params, Deck.class).result();
    }

    /**
     * Convenience overload of {@link #getDeck(Get)} for a bare deck reference.
     *
     * @param deck the deck to resolve, by id or name
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public Deck getDeck(Reference deck) {
        return getDeck(Get.of(deck));
    }

    /**
     * Gets native due-tree counts and total cards for a deck ({@code decks.getCounts}).
     *
     * @param params the deck reference, subdeck inclusion, and an optional session
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public DeckCounts getDeckCounts(GetCounts params) {
        log.info("Getting deck counts");
        return request("decks.getCounts", params, DeckCounts.class).result();
    }

    /**
     * Convenience overload of {@link #getDeckCounts(GetCounts)} for a bare deck reference,
     * leaving subdeck inclusion at the API default.
     *
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public DeckCounts getDeckCounts(Reference deck) {
        return getDeckCounts(GetCounts.of(deck));
    }

    /**
     * Lists decks in case-sensitive name order ({@code decks.list}).
     *
     * @return all decks
     * @throws AnkiConnectException if the API returns an error
     */
    public List<Deck> listDecks() {
        log.info("Listing decks");
        return request("decks.list", Map.of(), new TypeReference<AnkiConnectResponse<List<Deck>>>() { }).result();
    }

    /**
     * Renames a deck using native hierarchy handling ({@code decks.update}).
     *
     * @param params the deck reference, the new name, and an optional session
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public Deck updateDeck(Update params) {
        log.info("Updating deck to {}", params.name());
        return request("decks.update", params, Deck.class).result();
    }
}