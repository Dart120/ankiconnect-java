package ankiconnect.reviews.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The kind of a review.
 */
public enum ReviewKind {

    @JsonProperty("learning")
    LEARNING,

    @JsonProperty("review")
    REVIEW,

    @JsonProperty("relearning")
    RELEARNING,

    @JsonProperty("filtered")
    FILTERED,

    @JsonProperty("manual")
    MANUAL,

    @JsonProperty("rescheduled")
    RESCHEDULED
}