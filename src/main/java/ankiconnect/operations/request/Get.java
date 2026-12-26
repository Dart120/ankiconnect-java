package ankiconnect.operations.request;

import ankiconnect.shared.OperationHandle;

import java.util.Objects;

/**
 * Parameters for {@code operations.get}.
 *
 * @param operationId the id of the operation to inspect, e.g. from an
 *                    {@link OperationHandle}
 */
public record Get(String operationId) {

    public Get {
        Objects.requireNonNull(operationId, "operationId must not be null");
    }
}