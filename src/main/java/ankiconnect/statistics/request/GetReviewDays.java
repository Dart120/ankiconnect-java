package ankiconnect.statistics.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code statistics.getReviewDays}: read per-day review counts.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetReviewDays(SessionId session) {
}