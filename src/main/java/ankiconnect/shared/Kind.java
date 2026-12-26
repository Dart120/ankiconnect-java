package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The kind of a deck.
 */
public enum Kind {

    @JsonProperty("normal")
    NORMAL,

    /** A filtered deck, built from a search query. */
    @JsonProperty("filtered")
    FILTERED
}
