package ankiconnect.reviewer;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.reviewer.request.Answer;
import ankiconnect.reviewer.request.Get;
import ankiconnect.reviewer.request.PlayAudio;
import ankiconnect.reviewer.request.ShowAnswer;
import ankiconnect.reviewer.request.ShowQuestion;
import ankiconnect.reviewer.request.StartTimer;
import ankiconnect.reviewer.response.ReviewerState;
import ankiconnect.scheduling.response.AnswerResult;
import ankiconnect.shared.Ack;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code reviewer.*} endpoint group; obtain it via {@link AnkiConnect#reviewer()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #showAnswer(ShowAnswer)} calls {@code reviewer.showAnswer}.</p>
 *
 * <p>This group drives Anki's GUI, so it has unit tests only, not integration tests: the
 * endpoints mutate shared window state, complete on Qt's event loop rather than on a promise,
 * and only behave predictably while a GUI session is active. The library-side risk here —
 * request validation, DTO shape, and wiring — is covered by the unit tests.</p>
 *
 * <p>{@code answer} runs as an operation: it returns an {@link OperationHandle} whose result
 * is an {@link AnswerResult}. The other state-token methods take the token from
 * {@link #getReviewerState()}.</p>
 */
public class Reviewer extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Reviewer.class);

    public Reviewer(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Reads the reviewer's state ({@code reviewer.get}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public ReviewerState getReviewerState() {
        log.info("Getting reviewer state");
        return request("reviewer.get", new Get(null), ReviewerState.class).result();
    }

    /**
     * Shows the question side of the current card ({@code reviewer.showQuestion}).
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack showQuestion(ShowQuestion params) {
        log.info("Showing the question side");
        return request("reviewer.showQuestion", params, Ack.class).result();
    }

    /**
     * Convenience overload of {@link #showQuestion(ShowQuestion)} for a bare state token.
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack showQuestion(String stateToken) {
        return showQuestion(ShowQuestion.of(stateToken));
    }

    /**
     * Shows the answer side of the current card ({@code reviewer.showAnswer}).
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack showAnswer(ShowAnswer params) {
        log.info("Showing the answer side");
        return request("reviewer.showAnswer", params, Ack.class).result();
    }

    /**
     * Convenience overload of {@link #showAnswer(ShowAnswer)} for a bare state token.
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack showAnswer(String stateToken) {
        return showAnswer(ShowAnswer.of(stateToken));
    }

    /**
     * Plays the current card's audio ({@code reviewer.playAudio}).
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack playAudio(PlayAudio params) {
        log.info("Playing audio");
        return request("reviewer.playAudio", params, Ack.class).result();
    }

    /**
     * Convenience overload of {@link #playAudio(PlayAudio)} for a bare state token.
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack playAudio(String stateToken) {
        return playAudio(PlayAudio.of(stateToken));
    }

    /**
     * Starts the answer timer for the current card ({@code reviewer.startTimer}).
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack startTimer(StartTimer params) {
        log.info("Starting the timer");
        return request("reviewer.startTimer", params, Ack.class).result();
    }

    /**
     * Convenience overload of {@link #startTimer(StartTimer)} for a bare state token.
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public Ack startTimer(String stateToken) {
        return startTimer(StartTimer.of(stateToken));
    }

    /**
     * Answers the current card ({@code reviewer.answer}).
     *
     * <p>The operation's result is an {@link AnswerResult}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the reviewer is inactive or the API returns an error
     */
    public OperationHandle answerInReviewer(Answer params) {
        log.info("Answering the current card");
        return request("reviewer.answer", params, OperationHandle.class).result();
    }
}