package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The queue a card currently sits in.
 */
public enum CardQueue {

    @JsonProperty("new")
    NEW,

    @JsonProperty("learning")
    LEARNING,

    @JsonProperty("review")
    REVIEW,

    @JsonProperty("dayLearning")
    DAY_LEARNING,

    @JsonProperty("preview")
    PREVIEW,

    @JsonProperty("suspended")
    SUSPENDED,

    @JsonProperty("buriedByScheduler")
    BURIED_BY_SCHEDULER,

    @JsonProperty("buriedByUser")
    BURIED_BY_USER
}
