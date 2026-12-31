package ankiconnect.advanced;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.advanced.request.ImportReviews;
import ankiconnect.advanced.request.UpdateCardScheduling;
import ankiconnect.cards.response.Card;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code advanced.*} endpoint group; obtain it via {@link AnkiConnect#advanced()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #updateCardScheduling(UpdateCardScheduling)} calls {@code advanced.cards.update}.</p>
 *
 * <p>{@code reviews.import} runs as an operation: it returns an {@link OperationHandle} whose
 * result is a {@code Count}.</p>
 */
public class Advanced extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Advanced.class);

    public Advanced(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Patches a card's raw scheduling fields ({@code advanced.cards.update}).
     *
     * <p>The API rejects writes of identity fields and inconsistent coupled-state edits; moves,
     * due changes, and state transitions use the domain commands instead.</p>
     *
     * @throws AnkiConnectException if the card does not exist or the API returns an error
     */
    public Card updateCardScheduling(UpdateCardScheduling params) {
        log.info("Updating card scheduling {}", params.cardId());
        return request("advanced.cards.update", params, Card.class).result();
    }

    /**
     * Imports review history ({@code advanced.reviews.import}).
     *
     * <p>The operation's result is a {@code Count}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle importReviews(ImportReviews params) {
        log.info("Importing {} reviews", params.reviews().size());
        return request("advanced.reviews.import", params, OperationHandle.class).result();
    }
}