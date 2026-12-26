package ankiconnect.scheduling.response;

import ankiconnect.shared.Interval;
import ankiconnect.shared.Rating;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * One predicted answer.
 *
 * @param rating the rating the prediction is for
 * @param label the scheduler's label for the rating
 * @param interval the predicted interval, or {@code null} when the rating does not change it
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Prediction(Rating rating, String label, Interval interval) {
}