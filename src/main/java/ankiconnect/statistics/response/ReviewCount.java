package ankiconnect.statistics.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.time.LocalDate;

/**
 * Today's review statistics.
 *
 * @param count how many reviews happened today
 * @param day today's calendar day
 * @param dayNumber the scheduler's day number, or {@code null} when unknown
 * @param nextDayAt when the scheduler's next day begins
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ReviewCount(int count, LocalDate day, Integer dayNumber, Instant nextDayAt) {
}