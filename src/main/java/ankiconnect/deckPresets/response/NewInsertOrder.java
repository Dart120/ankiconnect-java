package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The order in which new cards are inserted into the queue.
 */
public enum NewInsertOrder {

    @JsonProperty("due")
    DUE,

    @JsonProperty("random")
    RANDOM;

}
