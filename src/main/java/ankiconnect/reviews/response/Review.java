package ankiconnect.reviews.response;

import ankiconnect.shared.EntityId;
import ankiconnect.shared.Interval;
import ankiconnect.shared.Rating;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;

/**
 * One entry of a card's review history.
 *
 * @param id the review id
 * @param cardId the reviewed card
 * @param answeredAt when the card was answered
 * @param rating the rating of the answer, or {@code null} for reviews without one
 * @param interval the interval scheduled by this review
 * @param previousInterval the interval scheduled before this review
 * @param factor the review's factor
 * @param elapsedMs how long answering took, in milliseconds
 * @param kind the kind of the review
 * @param syncSequence the collection's sync sequence at the time of the review, or {@code -1}
 *                     when unknown
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Review(EntityId id,
                     EntityId cardId,
                     Instant answeredAt,
                     Rating rating,
                     Interval interval,
                     Interval previousInterval,
                     ReviewFactor factor,
                     int elapsedMs,
                     ReviewKind kind,
                     int syncSequence) {
}