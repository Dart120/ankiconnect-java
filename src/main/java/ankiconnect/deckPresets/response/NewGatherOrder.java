package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The order in which new cards are gathered from decks.
 */
public enum NewGatherOrder {

    @JsonProperty("deck")
    DECK,

    @JsonProperty("deckThenRandomNotes")
    DECK_THEN_RANDOM_NOTES,

    @JsonProperty("lowestPosition")
    LOWEST_POSITION,

    @JsonProperty("highestPosition")
    HIGHEST_POSITION,

    @JsonProperty("randomNotes")
    RANDOM_NOTES,

    @JsonProperty("randomCards")
    RANDOM_CARDS;

}
