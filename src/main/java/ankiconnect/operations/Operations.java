package ankiconnect.operations;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.api.Api;
import ankiconnect.profiles.Profiles;
import ankiconnect.api.request.Execute;
import ankiconnect.operations.request.Cancel;
import ankiconnect.operations.request.Get;
import ankiconnect.operations.response.CancelResult;
import ankiconnect.profiles.request.Switch;
import ankiconnect.shared.Operation;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * The {@code operations.*} endpoint group; obtain it via {@link AnkiConnect#operations()}.
 *
 * <p>Operation-based endpoints ({@code collection.sync}, {@code profiles.switch},
 * {@code api.execute}, ...) return an {@link OperationHandle}; this group tracks them to
 * completion.</p>
 */
public class Operations extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Operations.class);

    public Operations(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Polls an operation's status and its eventual result or error ({@code operations.get}).
     *
     * <p>Only terminal operations carry a result or error; while pending, both are
     * {@code null}.</p>
     *
     * @param params the request, carrying the operation id
     * @return the operation's current state
     * @throws AnkiConnectException if the operation does not exist or the API returns an error
     */
    public Operation getOperation(Get params) {
        log.info("Getting operation {}", params.operationId());
        return request("operations.get", params, Operation.class).result();
    }

    /**
     * Convenience overload of {@link #getOperation(Get)} for a bare operation id.
     *
     * @param operationId the id of the operation, e.g. from an {@link OperationHandle}
     * @return the operation's current state
     * @throws AnkiConnectException if the operation does not exist or the API returns an error
     */
    public Operation getOperation(String operationId) {
        return getOperation(new Get(operationId));
    }

    /**
     * Waits for an operation to reach a terminal state, polling {@link #getOperation(String)}
     * with increasing delays.
     *
     * <p>The timeout is a client choice: it does not cancel server work. A timed-out operation
     * keeps running; retain its handle to poll it later.</p>
     *
     * @param handle the operation to wait for, e.g. from {@link Api#execute(Execute)}
     *               or {@link Profiles#switchProfile(Switch)}
     * @param timeout how long to wait before giving up
     * @return the terminal operation; a succeeded operation carries its final result
     * @throws AnkiConnectException if the operation fails or is cancelled (carrying the
     *                              operation's error), or the timeout elapses while it is
     *                              still pending
     */
    public Operation waitForOperation(OperationHandle handle, Duration timeout) {
        log.info("Waiting for operation {}", handle.operationId());
        long deadline = System.nanoTime() + timeout.toNanos();
        double delaySeconds = 0.25;
        while (true) {
            Operation operation = getOperation(handle.operationId());
            if (operation.isSucceeded()) {
                return operation;
            }
            if (operation.isTerminal()) {
                if (operation.error() != null) {
                    throw new AnkiConnectException(operation.error());
                }
                throw new AnkiConnectException("Operation " + handle.operationId()
                        + " ended in state " + operation.state());
            }
            if (System.nanoTime() >= deadline) {
                throw new AnkiConnectException("Operation " + handle.operationId()
                        + " is still pending; it was not cancelled");
            }
            try {
                Thread.sleep((long) (delaySeconds * 1000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new AnkiConnectException("Interrupted while waiting for operation "
                        + handle.operationId(), e);
            }
            delaySeconds = Math.min(delaySeconds * 1.5, 2.0);
        }
    }

    /**
     * Requests cancellation of a running operation ({@code operations.cancel}), without
     * claiming rollback.
     *
     * <p>Already terminal operations return {@code requested=false}. Queued operations can
     * cancel; running operations use native cancellation only. A cancellation request may lose
     * a race with success.</p>
     *
     * @param params the request, carrying the operation id
     * @return whether cancellation was requested
     * @throws AnkiConnectException if the operation does not exist or cancellation is
     *                              unsupported
     */
    public CancelResult cancelOperation(Cancel params) {
        log.info("Cancelling operation {}", params.operationId());
        return request("operations.cancel", params, CancelResult.class).result();
    }

    /**
     * Convenience overload of {@link #cancelOperation(Cancel)} for a bare operation id.
     *
     * @param operationId the id of the operation to cancel
     * @return whether cancellation was requested
     * @throws AnkiConnectException if the operation does not exist or cancellation is
     *                              unsupported
     */
    public CancelResult cancelOperation(String operationId) {
        return cancelOperation(new Cancel(operationId));
    }
}