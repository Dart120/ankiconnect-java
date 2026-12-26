package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The scope in which duplicate notes are checked.
 */
public enum Scope {

    /** Across the whole collection. */
    @JsonProperty("collection")
    COLLECTIONS,

    /** Within a single deck. */
    @JsonProperty("deck")
    DECK
}
