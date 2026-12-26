package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The order in which new cards are sorted within a gather batch.
 */
public enum NewSortOrder {

    @JsonProperty("template")
    TEMPLATE,

    @JsonProperty("none")
    NONE,

    @JsonProperty("templateThenRandom")
    TEMPLATE_THEN_RANDOM,

    @JsonProperty("randomNoteThenTemplate")
    RANDOM_NOTE_THEN_TEMPLATE,

    @JsonProperty("randomCard")
    RANDOM_CARD;

}
