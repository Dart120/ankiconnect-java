package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * How new cards mix with reviews.
 */
public enum NewMix {

    @JsonProperty("mixed")
    MIXED,

    @JsonProperty("afterReviews")
    AFTER_REVIEWS,

    @JsonProperty("beforeReviews")
    BEFORE_REVIEWS;

}
