package ankiconnect.reviewer.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The side of the card the reviewer currently shows.
 */
public enum ReviewerSide {

    @JsonProperty("question")
    QUESTION,

    @JsonProperty("answer")
    ANSWER,

    @JsonProperty("none")
    NONE
}