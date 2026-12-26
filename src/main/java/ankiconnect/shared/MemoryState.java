package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The FSRS memory state of a card, present when the FSRS scheduler is active.
 *
 * @param difficulty the card's difficulty, on a 0-10 scale
 * @param stabilityDays the card's stability, in days
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record MemoryState(double difficulty, double stabilityDays) {
}