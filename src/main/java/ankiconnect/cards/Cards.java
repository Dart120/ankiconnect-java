package ankiconnect.cards;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.cards.request.Get;
import ankiconnect.cards.request.GetMany;
import ankiconnect.cards.request.Move;
import ankiconnect.cards.request.Render;
import ankiconnect.cards.request.Search;
import ankiconnect.cards.request.SetFlags;
import ankiconnect.cards.request.SetSuspended;
import ankiconnect.cards.response.Card;
import ankiconnect.cards.response.CardFlagItem;
import ankiconnect.cards.response.CardGetItem;
import ankiconnect.cards.response.CardMoveItem;
import ankiconnect.cards.response.CardSuspensionItem;
import ankiconnect.cards.response.RenderedCard;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.IdPage;
import ankiconnect.shared.Items;
import ankiconnect.shared.Reference;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * The {@code cards.*} endpoint group; obtain it via {@link AnkiConnect#cards()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #searchCards(Search)} calls {@code cards.search}.</p>
 */
public class Cards extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Cards.class);

    public Cards(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Reads stored card state without rendering or predicting answers ({@code cards.get}).
     *
     * @param params the request, carrying the card id and an optional session
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public Card getCard(Get params) {
        log.info("Getting card {}", params.id());
        return request("cards.get", params, Card.class).result();
    }

    /**
     * Convenience overload of {@link #getCard(Get)} for a bare card id.
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public Card getCard(EntityId id) {
        return getCard(Get.of(id));
    }

    /**
     * Gets cards in input order ({@code cards.getMany}).
     *
     * <p>Items correspond to the input ids by index; a card that could not be retrieved carries
     * an error (see {@link CardGetItem#isError()}).</p>
     *
     * @param params the request, carrying the card ids and an optional session
     * @return one item per requested id
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardGetItem> getCardsMany(GetMany params) {
        log.info("Getting {} cards", params.ids().size());
        return request("cards.getMany", params, new TypeReference<AnkiConnectResponse<Items<CardGetItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #getCardsMany(GetMany)} for a bare list of card ids.
     *
     * @param ids the card ids to retrieve
     * @return one item per requested id
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardGetItem> getCardsMany(List<EntityId> ids) {
        return getCardsMany(GetMany.of(ids));
    }

    /**
     * Moves cards to another deck ({@code cards.move}).
     *
     * <p>Items correspond to the input ids by index; a move that failed carries an error (see
     * {@link CardMoveItem#isError()}).</p>
     *
     * @param params the cards to move, the target deck, and an optional session
     * @return one item per input card
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardMoveItem> moveCards(Move params) {
        log.info("Moving {} cards", params.ids().size());
        return request("cards.move", params, new TypeReference<AnkiConnectResponse<Items<CardMoveItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #moveCards(Move)} for bare card ids and a target deck.
     *
     * @param deck the target deck, by id or name
     * @return one item per input card
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardMoveItem> moveCards(List<EntityId> ids, Reference deck) {
        return moveCards(Move.of(ids, deck));
    }

    /**
     * Renders a stored card with Anki rendering ({@code cards.render}).
     *
     * @param params the request, carrying the card id and an optional session
     * @return the rendered question and answer HTML, plus the card's CSS
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public RenderedCard renderCard(Render params) {
        log.info("Rendering card {}", params.id());
        return request("cards.render", params, RenderedCard.class).result();
    }

    /**
     * Convenience overload of {@link #renderCard(Render)} for a bare card id.
     *
     * @return the rendered question and answer HTML, plus the card's CSS
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public RenderedCard renderCard(EntityId id) {
        return renderCard(Render.of(id));
    }

    /**
     * Searches cards with an Anki search query ({@code cards.search}).
     *
     * <p>The query syntax matches the Anki browser; see
     * <a href="https://docs.ankiweb.net/searching.html">the Anki searching documentation</a>.</p>
     *
     * @param params the query plus optional limit, cursor, sort order, and session
     * @return a page of matching card ids and the cursor for the next page
     * @throws AnkiConnectException if the API returns an error
     */
    public IdPage searchCards(Search params) {
        log.info("Searching cards with query: {}", params.query());
        return request("cards.search", params, new TypeReference<AnkiConnectResponse<IdPage>>() { }).result();
    }

    /**
     * Convenience overload of {@link #searchCards(Search)} for a bare query string.
     *
     * @param query the Anki search query, e.g. {@code "deck:Default"}
     * @return a page of matching card ids and the cursor for the next page
     * @throws AnkiConnectException if the API returns an error
     */
    public IdPage searchCards(String query) {
        return searchCards(Search.of(query));
    }

    /**
     * Sets the user flag on cards ({@code cards.setFlags}).
     *
     * <p>Items correspond to the input ids by index; a failure carries an error (see
     * {@link CardFlagItem#isError()}).</p>
     *
     * @param params the cards to flag, the flag (0-7), and an optional session
     * @return one item per input card
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardFlagItem> setCardFlags(SetFlags params) {
        log.info("Setting flag {} on {} cards", params.flag(), params.ids().size());
        return request("cards.setFlags", params, new TypeReference<AnkiConnectResponse<Items<CardFlagItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #setCardFlags(SetFlags)} for bare card ids and a flag.
     *
     * @param flag the flag to set, from 0 (no flag) to 7
     * @return one item per input card
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardFlagItem> setCardFlags(List<EntityId> ids, int flag) {
        return setCardFlags(SetFlags.of(ids, flag));
    }

    /**
     * Suspends or restores cards, idempotently ({@code cards.setSuspended}).
     *
     * <p>Items correspond to the input ids by index; a failure carries an error (see
     * {@link CardSuspensionItem#isError()}).</p>
     *
     * @param params the cards to suspend or restore, the direction, and an optional session
     * @return one item per input card
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardSuspensionItem> setCardsSuspended(SetSuspended params) {
        log.info("{} cards", params.suspended() ? "Suspending" : "Restoring");
        return request("cards.setSuspended", params, new TypeReference<AnkiConnectResponse<Items<CardSuspensionItem>>>() { }).result().items();
    }

    /**
     * Convenience overload of {@link #setCardsSuspended(SetSuspended)} for bare card ids.
     *
     * @param ids the cards to suspend or restore
     * @param suspended whether to suspend ({@code true}) or restore ({@code false}) the cards
     * @return one item per input card
     * @throws AnkiConnectException if the API returns a top-level error
     */
    public List<CardSuspensionItem> setCardsSuspended(List<EntityId> ids, boolean suspended) {
        return setCardsSuspended(SetSuspended.of(ids, suspended));
    }
}