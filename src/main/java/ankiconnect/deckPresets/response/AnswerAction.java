package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The action offered on the answer side after answering.
 */
public enum AnswerAction {

    @JsonProperty("buryCard")
    BURY_CARD,

    @JsonProperty("again")
    AGAIN,

    @JsonProperty("good")
    GOOD,

    @JsonProperty("hard")
    HARD,

    @JsonProperty("showReminder")
    SHOW_REMINDER;

}
