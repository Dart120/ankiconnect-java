package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The action taken when a card becomes a leech.
 */
public enum LeechAction {

    @JsonProperty("suspend")
    SUSPEND,

    @JsonProperty("tagOnly")
    TAG_ONLY;

}
