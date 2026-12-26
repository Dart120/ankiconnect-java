package ankiconnect.scheduling;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.scheduling.request.Answer;
import ankiconnect.scheduling.request.AnswerMany;
import ankiconnect.scheduling.request.Get;
import ankiconnect.scheduling.request.GetDue;
import ankiconnect.scheduling.request.GetQueue;
import ankiconnect.scheduling.request.Predict;
import ankiconnect.scheduling.request.RepositionNewCards;
import ankiconnect.scheduling.request.Reset;
import ankiconnect.scheduling.request.SetDueDates;
import ankiconnect.scheduling.response.AnswerResult;
import ankiconnect.scheduling.response.DueInfo;
import ankiconnect.scheduling.response.Predictions;
import ankiconnect.scheduling.response.SchedulingQueue;
import ankiconnect.shared.Ack;
import ankiconnect.shared.Count;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.ItemResult;
import ankiconnect.shared.Items;
import ankiconnect.shared.SchedulingState;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * The {@code scheduling.*} endpoint group; obtain it via {@link AnkiConnect#scheduling()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #answerCard(Answer)} calls {@code scheduling.answer}.</p>
 */
public class Scheduling extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Scheduling.class);

    public Scheduling(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Answers one card outside the reviewer ({@code scheduling.answer}).
     *
     * <p>Suspended, buried, and filtered-preview cards are rejected; for the active GUI card use
     * the reviewer instead.</p>
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public AnswerResult answerCard(Answer params) {
        log.info("Answering card {}", params.cardId());
        return request("scheduling.answer", params, AnswerResult.class).result();
    }

    /**
     * Answers several cards in one request ({@code scheduling.answerMany}).
     *
     * <p>Per-card outcomes may fail individually; check
     * {@link ItemResult#isError()} on each result.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<ItemResult<AnswerResult>> answerCardsMany(AnswerMany params) {
        log.info("Answering {} cards in one request", params.answers().size());
        return request("scheduling.answerMany", params,
                new TypeReference<AnkiConnectResponse<Items<ItemResult<AnswerResult>>>>() { }).result().items();
    }

    /**
     * Reads a card's scheduling state ({@code scheduling.get}).
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public SchedulingState getScheduling(Get params) {
        log.info("Getting scheduling state of card {}", params.cardId());
        return request("scheduling.get", params, SchedulingState.class).result();
    }

    /**
     * Convenience overload of {@link #getScheduling(Get)} for a bare card id.
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public SchedulingState getScheduling(EntityId cardId) {
        return getScheduling(Get.of(cardId));
    }

    /**
     * Checks whether a card is due ({@code scheduling.getDue}).
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public DueInfo getDueInfo(GetDue params) {
        log.info("Getting due info of card {}", params.cardId());
        return request("scheduling.getDue", params, DueInfo.class).result();
    }

    /**
     * Convenience overload of {@link #getDueInfo(GetDue)} for a bare card id.
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public DueInfo getDueInfo(EntityId cardId) {
        return getDueInfo(GetDue.of(cardId));
    }

    /**
     * Reads the queue of the currently selected deck ({@code scheduling.getQueue}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public SchedulingQueue getQueue(GetQueue params) {
        log.info("Getting scheduling queue");
        return request("scheduling.getQueue", params, SchedulingQueue.class).result();
    }

    /**
     * Convenience overload of {@link #getQueue(GetQueue)} with the default fetch limit.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public SchedulingQueue getQueue() {
        return getQueue(GetQueue.of());
    }

    /**
     * Predicts the scheduler's answers for a card ({@code scheduling.predict}).
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public Predictions predictAnswers(Predict params) {
        log.info("Predicting answers for card {}", params.cardId());
        return request("scheduling.predict", params, Predictions.class).result();
    }

    /**
     * Convenience overload of {@link #predictAnswers(Predict)} for a bare card id.
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public Predictions predictAnswers(EntityId cardId) {
        return predictAnswers(Predict.of(cardId));
    }

    /**
     * Assigns positions to active new cards ({@code scheduling.repositionNewCards}).
     *
     * @throws AnkiConnectException if the cards are not active new cards or the API returns an
     *              error
     */
    public Count repositionNewCards(RepositionNewCards params) {
        log.info("Repositioning {} new cards", params.cardIds().size());
        return request("scheduling.repositionNewCards", params, Count.class).result();
    }

    /**
     * Resets cards to their pre-learning state ({@code scheduling.reset}).
     *
     * <p>Per-card outcomes may fail individually; check
     * {@link ItemResult#isError()} on each result.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<ItemResult<Ack>> resetCards(Reset params) {
        log.info("Resetting {} cards", params.cardIds().size());
        return request("scheduling.reset", params,
                new TypeReference<AnkiConnectResponse<Items<ItemResult<Ack>>>>() { }).result().items();
    }

    /**
     * Sets the due date of cards ({@code scheduling.setDueDate}).
     *
     * <p>Per-card outcomes may fail individually; check
     * {@link ItemResult#isError()} on each result.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public List<ItemResult<Ack>> setDueDates(SetDueDates params) {
        log.info("Setting due dates of {} cards", params.cardIds().size());
        return request("scheduling.setDueDate", params,
                new TypeReference<AnkiConnectResponse<Items<ItemResult<Ack>>>>() { }).result().items();
    }
}