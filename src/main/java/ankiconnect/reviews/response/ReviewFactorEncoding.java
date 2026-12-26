package ankiconnect.reviews.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The encoding of a review's factor value.
 */
public enum ReviewFactorEncoding {

    @JsonProperty("legacySm2EasePermille")
    LEGACY_SM2_EASE_PERMILLE,

    @JsonProperty("fsrsNormalizedDifficulty")
    FSRS_NORMALIZED_DIFFICULTY,

    @JsonProperty("unknown")
    UNKNOWN
}