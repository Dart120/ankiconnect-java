package ankiconnect.reviews.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The factor of a review: an encoded ease or difficulty value.
 *
 * @param encoding how the value is encoded
 * @param value the factor value, not negative
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ReviewFactor(ReviewFactorEncoding encoding, int value) {
}