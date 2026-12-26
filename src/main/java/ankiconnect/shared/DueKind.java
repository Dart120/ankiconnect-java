package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The kind of a {@link Due} value.
 */
public enum DueKind {

    /** A position in the new queue. */
    @JsonProperty("position")
    POSITION,

    @JsonProperty("timestamp")
    TIMESTAMP,

    @JsonProperty("day")
    DAY
}