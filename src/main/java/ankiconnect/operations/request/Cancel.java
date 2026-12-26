package ankiconnect.operations.request;

import ankiconnect.shared.OperationHandle;

import java.util.Objects;

/**
 * Parameters for {@code operations.cancel}: requests cancellation of a supported operation
 * without claiming rollback.
 *
 * <p>Already terminal operations return {@code requested=false}. Queued operations can cancel;
 * running operations use native cancellation only. A cancellation request may lose a race with
 * success.</p>
 *
 * @param operationId the id of the operation to cancel, e.g. from an
 *                    {@link OperationHandle}
 */
public record Cancel(String operationId) {

    public Cancel {
        Objects.requireNonNull(operationId, "operationId must not be null");
    }
}