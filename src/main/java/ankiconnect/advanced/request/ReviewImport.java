package ankiconnect.advanced.request;

import ankiconnect.reviews.response.ReviewFactor;
import ankiconnect.reviews.response.ReviewKind;
import ankiconnect.shared.EntityId;
import ankiconnect.shared.Interval;
import ankiconnect.shared.Rating;

import java.util.Objects;

/**
 * One review record to import. The answered time is derived from the review's id.
 *
 * @param id the review's id; it must not exist in the collection or repeat within the import
 * @param cardId the reviewed card's id
 * @param rating the given rating, or {@code null} when none
 * @param interval the interval after the review
 * @param previousInterval the interval before the review
 * @param factor the review's ease or difficulty factor
 * @param elapsedMs how long the answer took, in milliseconds
 * @param kind the review's kind
 */
public record ReviewImport(EntityId id,
                           EntityId cardId,
                           Rating rating,
                           Interval interval,
                           Interval previousInterval,
                           ReviewFactor factor,
                           long elapsedMs,
                           ReviewKind kind) {

    public ReviewImport {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(cardId, "cardId must not be null");
        Objects.requireNonNull(interval, "interval must not be null");
        Objects.requireNonNull(previousInterval, "previousInterval must not be null");
        Objects.requireNonNull(factor, "factor must not be null");
        Objects.requireNonNull(kind, "kind must not be null");
    }
}