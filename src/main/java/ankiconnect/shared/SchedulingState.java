package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The scheduling state of a card: its type, queue, due value, and scheduler counters.
 *
 * @param type the scheduling state of the card
 * @param queue the queue the card sits in
 * @param due the card's due value
 * @param intervalDays the card's interval, in days
 * @param learningIntervalSeconds the learning interval in seconds, or {@code null} when not
 *                                applicable
 * @param remainingSteps the number of remaining learning or relearning steps
 * @param repetitions the number of successful reviews
 * @param lapses the number of times the card has been forgotten
 * @param sm2EasePermille the SM-2 ease factor, permille (divided by 1000)
 * @param fsrsMemory the FSRS memory state, or {@code null} when not applicable
 * @param desiredRetention the desired retention, or {@code null} when not applicable
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record SchedulingState(SchedulingType type,
                              CardQueue queue,
                              Due due,
                              int intervalDays,
                              Integer learningIntervalSeconds,
                              int remainingSteps,
                              int repetitions,
                              int lapses,
                              int sm2EasePermille,
                              MemoryState fsrsMemory,
                              Double desiredRetention) {
}