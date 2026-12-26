package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The scheduler a collection uses.
 */
public enum Scheduler {

    @JsonProperty("sm2")
    SM2,

    @JsonProperty("fsrs")
    FSRS
}