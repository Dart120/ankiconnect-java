package ankiconnect.reviews.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The id of the latest review, if any.
 *
 * @param id the latest review id, or {@code null} when no review matches
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record LatestReviewId(EntityId id) {
}