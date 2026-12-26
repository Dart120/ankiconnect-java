package ankiconnect.statistics.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDate;

/**
 * The number of reviews on one day.
 *
 * @param day the calendar day
 * @param count how many reviews happened that day
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ReviewDay(LocalDate day, int count) {
}