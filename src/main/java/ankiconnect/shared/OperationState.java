package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The state of a long-running operation.
 */
public enum OperationState {

    /** Queued but not started; no result or error. */
    @JsonProperty("queued")
    QUEUED,

    /** Running; no result or error. */
    @JsonProperty("running")
    RUNNING,

    /** Waiting for user interaction in Anki; no result or error. */
    @JsonProperty("waitingForUser")
    WAITING_FOR_USER,

    /** Finished successfully; carries the final result. */
    @JsonProperty("succeeded")
    SUCCEEDED,

    @JsonProperty("failed")
    FAILED,

    @JsonProperty("cancelled")
    CANCELLED
}