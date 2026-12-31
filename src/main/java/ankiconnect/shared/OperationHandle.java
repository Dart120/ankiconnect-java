package ankiconnect.shared;

import ankiconnect.operations.Operations;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The handle returned by methods that run as an operation ({@code api.execute},
 * {@code profiles.switch}).
 *
 * <p>Observe completion with {@code operations.get} (see
 * {@link Operations#getOperation(String)}), which eventually carries the final
 * result in an {@link Operation}.</p>
 *
 * @param operationId the id of the created operation
 * @param method the method the operation runs
 * @param session the collection session pinned for the operation, or {@code null}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record OperationHandle(String operationId, String method, SessionId session) {
}