package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The order in which review cards are selected.
 */
public enum ReviewOrder {

    @JsonProperty("day")
    DAY,

    @JsonProperty("dayThenDeck")
    DAY_THEN_DECK,

    @JsonProperty("deckThenDay")
    DECK_THEN_DAY,

    @JsonProperty("intervalAscending")
    INTERVAL_ASCENDING,

    @JsonProperty("intervalDescending")
    INTERVAL_DESCENDING,

    @JsonProperty("easeAscending")
    EASE_ASCENDING,

    @JsonProperty("easeDescending")
    EASE_DESCENDING,

    @JsonProperty("retrievabilityAscending")
    RETRIEVABILITY_ASCENDING,

    @JsonProperty("retrievabilityDescending")
    RETRIEVABILITY_DESCENDING,

    @JsonProperty("relativeOverdueness")
    RELATIVE_OVERDUE_NESS,

    @JsonProperty("random")
    RANDOM,

    @JsonProperty("added")
    ADDED,

    @JsonProperty("reverseAdded")
    REVERSE_ADDED;

}
