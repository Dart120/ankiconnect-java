package ankiconnect.advanced.request;

import ankiconnect.shared.MemoryState;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * A partial update to a card's raw scheduling fields; at least one property must be supplied.
 * Only the supplied properties change.
 *
 * <p>The API rejects writes of identity fields (id, noteId, deck, template, queue, type, due,
 * modified, usn): moves, due changes, and state transitions use the domain commands instead.
 * Inconsistent coupled-state edits are rejected rather than inferred.</p>
 *
 * @param intervalDays the card's interval, in days, or {@code null} to leave it unchanged
 * @param sm2EasePermille the SM-2 ease, in permille, or {@code null} to leave it unchanged
 * @param repetitions the number of repetitions, or {@code null} to leave it unchanged
 * @param lapses the number of lapses, or {@code null} to leave it unchanged
 * @param remainingSteps the number of remaining learning steps, or {@code null} to leave it
 *                  unchanged
 * @param fsrsMemory the card's FSRS memory state, or {@code null} to leave it unchanged
 * @param customData the card's custom data as a string, or {@code null} to leave it unchanged
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record RawCardPatch(Integer intervalDays,
                           Integer sm2EasePermille,
                           Integer repetitions,
                           Integer lapses,
                           Integer remainingSteps,
                           MemoryState fsrsMemory,
                           String customData) {

    public RawCardPatch {
        boolean anySet = false;
        anySet |= intervalDays != null;
        anySet |= sm2EasePermille != null;
        anySet |= repetitions != null;
        anySet |= lapses != null;
        anySet |= remainingSteps != null;
        anySet |= fsrsMemory != null;
        anySet |= customData != null;
        if (!anySet) {
            throw new IllegalStateException("At least one property must be supplied");
        }
    }
}