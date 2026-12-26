package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The scheduling state of a card.
 */
public enum SchedulingType {

    /** A card that has never been learned. */
    @JsonProperty("new")
    NEW,

    /** A card in the learning phase. */
    @JsonProperty("learning")
    LEARNING,

    /** A card in the review phase. */
    @JsonProperty("review")
    REVIEW,

    /** A card being relearned after a lapse. */
    @JsonProperty("relearning")
    RELEARNING
}