package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The action taken on the question side when answered.
 */
public enum QuestionAction {

    @JsonProperty("showAnswer")
    SHOW_ANSWER,

    @JsonProperty("showReminder")
    SHOW_REMINDER;

}
