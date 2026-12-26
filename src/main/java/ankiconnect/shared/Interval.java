package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A scheduler interval: a value in seconds or days.
 *
 * @param value the interval value, not negative
 * @param unit the unit of the value
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Interval(int value, IntervalUnit unit) {
}