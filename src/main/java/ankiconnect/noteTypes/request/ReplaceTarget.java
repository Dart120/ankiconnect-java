package ankiconnect.noteTypes.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The template parts {@code noteTypes.replaceText} searches; all parts are searched when the
 * list is omitted.
 */
public enum ReplaceTarget {

    @JsonProperty("question")
    QUESTION,

    @JsonProperty("answer")
    ANSWER,

    @JsonProperty("css")
    CSS
}