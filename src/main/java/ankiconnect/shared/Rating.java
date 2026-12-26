package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The rating of an answer.
 */
public enum Rating {

    @JsonProperty("again")
    AGAIN,

    @JsonProperty("hard")
    HARD,

    @JsonProperty("good")
    GOOD,

    @JsonProperty("easy")
    EASY
}