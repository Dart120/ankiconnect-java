package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The unit of an {@link Interval} value.
 */
public enum IntervalUnit {

    @JsonProperty("seconds")
    SECONDS,

    @JsonProperty("days")
    DAYS
}