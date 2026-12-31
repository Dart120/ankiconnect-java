package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * The state of a long-running operation, as returned by {@code operations.get}.
 *
 * <p>{@code result} and {@code error} are mutually exclusive and absent while the operation is
 * pending. The result shape depends on {@code method} — for example, {@code api.execute} yields
 * a batch result of {@link BatchItem}s — see the method's entry in the API reference.</p>
 *
 * @param operationId the id of the operation
 * @param method the method the operation runs
 * @param session the collection session pinned for the operation, or {@code null}
 * @param createdAt when the operation was created, as an ISO-8601 string
 * @param updatedAt when the operation was last updated, as an ISO-8601 string
 * @param cancellable whether cancellation is supported
 * @param progress progress information, or {@code null}
 * @param state the operation's current state
 * @param result the final result once succeeded, as free-form JSON, or {@code null} otherwise
 * @param error the error once failed or cancelled, or {@code null} otherwise
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Operation(String operationId,
                        String method,
                        SessionId session,
                        String createdAt,
                        String updatedAt,
                        boolean cancellable,
                        Progress progress,
                        OperationState state,
                        JsonNode result,
                        ApiError error) {

    /** @return whether the operation has reached a terminal state (succeeded, failed, or cancelled) */
    public boolean isTerminal() {
        return state == OperationState.SUCCEEDED
                || state == OperationState.FAILED
                || state == OperationState.CANCELLED;
    }

    /** @return whether the operation succeeded */
    public boolean isSucceeded() {
        return state == OperationState.SUCCEEDED;
    }
}