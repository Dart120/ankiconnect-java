package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * How day-learning cards mix with reviews.
 */
public enum DayLearningMix {

    @JsonProperty("mixed")
    MIXED,

    @JsonProperty("afterReviews")
    AFTER_REVIEWS,

    @JsonProperty("beforeReviews")
    BEFORE_REVIEWS;

}
