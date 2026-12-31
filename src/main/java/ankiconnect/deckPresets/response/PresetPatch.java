package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * A partial update to a deck preset's settings; at least one property must be supplied. Only
 * the supplied properties change.
 *
 * @param learnStepsMinutes the learning steps, in minutes, or {@code null} to leave unchanged
 * @param relearnStepsMinutes the relearning (lapse) steps, in minutes, or {@code null} to leave
 *                            unchanged
 * @param fsrsParameters4 the legacy 4-parameter FSRS weights, or {@code null} to leave unchanged
 * @param fsrsParameters5 the 5-parameter FSRS weights, or {@code null} to leave unchanged
 * @param fsrsParameters6 the 6-parameter FSRS weights, or {@code null} to leave unchanged
 * @param newPerDay the maximum number of new cards introduced per day, or {@code null} to leave
 *                  unchanged
 * @param reviewsPerDay the maximum number of review cards shown per day, or {@code null} to
 *                      leave unchanged
 * @param leechThreshold the number of lapses before a card becomes a leech, or {@code null} to
 *                       leave unchanged
 * @param answerTimeLimitSeconds the answer time limit, in seconds (0 for no limit), or
 *                               {@code null} to leave unchanged
 * @param maximumIntervalDays the maximum review interval, in days, or {@code null} to leave
 *                            unchanged
 * @param minimumLapseIntervalDays the minimum interval applied after a lapse, in days, or
 *                                 {@code null} to leave unchanged
 * @param graduatingGoodDays the interval, in days, applied when graduating a card with Good, or
 *                           {@code null} to leave unchanged
 * @param graduatingEasyDays the interval, in days, applied when graduating a card with Easy, or
 *                           {@code null} to leave unchanged
 * @param initialEase the initial SM-2 ease factor, or {@code null} to leave unchanged
 * @param easyMultiplier the SM-2 ease bonus applied for Easy answers, or {@code null} to leave
 *                       unchanged
 * @param hardMultiplier the SM-2 interval multiplier applied for Hard answers, or {@code null}
 *                       to leave unchanged
 * @param lapseMultiplier the SM-2 interval multiplier applied after a lapse, or {@code null} to
 *                        leave unchanged
 * @param intervalMultiplier the global SM-2 interval multiplier, or {@code null} to leave
 *                           unchanged
 * @param desiredRetention the FSRS target retention probability, or {@code null} to leave
 *                         unchanged
 * @param historicalRetention the retention rate assumed for reviews recorded before FSRS was
 *                            enabled, or {@code null} to leave unchanged
 * @param newInsertOrder the order new cards are inserted into the new queue, or {@code null} to
 *                       leave unchanged
 * @param newGatherOrder the order new cards are gathered from decks, or {@code null} to leave
 *                       unchanged
 * @param newSortOrder the order new cards are sorted in within a gather batch, or {@code null}
 *                     to leave unchanged
 * @param reviewOrder the order review cards are selected in, or {@code null} to leave unchanged
 * @param newMix how new cards mix with reviews, or {@code null} to leave unchanged
 * @param dayLearningMix how day-learning cards mix with reviews, or {@code null} to leave
 *                       unchanged
 * @param leechAction the action taken when a card becomes a leech, or {@code null} to leave
 *                    unchanged
 * @param questionAction the action taken on the question side when answered, or {@code null} to
 *                       leave unchanged
 * @param answerAction the action offered on the answer side after answering, or {@code null} to
 *                     leave unchanged
 * @param easyDaysPercentages the per-weekday card-load percentages, Sunday first, or
 *                            {@code null} to leave unchanged
 * @param ignoreReviewsBefore reviews before this date are ignored by FSRS, as an ISO-8601
 *                            date, or {@code null} to leave unchanged
 * @param parameterSearch the search used to select cards for FSRS parameter optimization, or
 *                        {@code null} to leave unchanged
 * @param questionDisplaySeconds how long the question is shown before auto-advancing, in
 *                               seconds (0 to disable), or {@code null} to leave unchanged
 * @param answerDisplaySeconds how long the answer is shown before auto-advancing, in seconds
 *                             (0 to disable), or {@code null} to leave unchanged
 * @param disableAutoplay whether to disable automatic audio playback, or {@code null} to leave
 *                        unchanged
 * @param showTimer whether to show the answer timer, or {@code null} to leave unchanged
 * @param stopTimerOnAnswer whether to stop the answer timer once the answer is shown, or
 *                          {@code null} to leave unchanged
 * @param waitForAudio whether to wait for audio to finish before auto-advancing, or
 *                     {@code null} to leave unchanged
 * @param skipQuestionOnAnswerReplay whether to skip the question side when replaying audio
 *                                   from the answer side, or {@code null} to leave unchanged
 * @param buryNew whether to bury sibling new cards, or {@code null} to leave unchanged
 * @param buryReviews whether to bury sibling review cards, or {@code null} to leave unchanged
 * @param buryDayLearning whether to bury sibling day-learning cards, or {@code null} to leave
 *                        unchanged
 * @param newPerDayMinimum the minimum number of new cards per day guaranteed regardless of
 *                         deck-level limits, or {@code null} to leave unchanged
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PresetPatch(List<Double> learnStepsMinutes,
                          List<Double> relearnStepsMinutes,
                          List<Double> fsrsParameters4,
                          List<Double> fsrsParameters5,
                          List<Double> fsrsParameters6,
                          Integer newPerDay,
                          Integer reviewsPerDay,
                          Integer leechThreshold,
                          Integer answerTimeLimitSeconds,
                          Integer maximumIntervalDays,
                          Integer minimumLapseIntervalDays,
                          Integer graduatingGoodDays,
                          Integer graduatingEasyDays,
                          Double initialEase,
                          Double easyMultiplier,
                          Double hardMultiplier,
                          Double lapseMultiplier,
                          Double intervalMultiplier,
                          Double desiredRetention,
                          Double historicalRetention,
                          NewInsertOrder newInsertOrder,
                          NewGatherOrder newGatherOrder,
                          NewSortOrder newSortOrder,
                          ReviewOrder reviewOrder,
                          NewMix newMix,
                          DayLearningMix dayLearningMix,
                          LeechAction leechAction,
                          QuestionAction questionAction,
                          AnswerAction answerAction,
                          List<Double> easyDaysPercentages,
                          String ignoreReviewsBefore,
                          String parameterSearch,
                          Double questionDisplaySeconds,
                          Double answerDisplaySeconds,
                          Boolean disableAutoplay,
                          Boolean showTimer,
                          Boolean stopTimerOnAnswer,
                          Boolean waitForAudio,
                          Boolean skipQuestionOnAnswerReplay,
                          Boolean buryNew,
                          Boolean buryReviews,
                          Boolean buryDayLearning,
                          Integer newPerDayMinimum
) {

    public PresetPatch {
        boolean anySet = false;
        anySet |= learnStepsMinutes != null;
        anySet |= relearnStepsMinutes != null;
        anySet |= fsrsParameters4 != null;
        anySet |= fsrsParameters5 != null;
        anySet |= fsrsParameters6 != null;
        anySet |= newPerDay != null;
        anySet |= reviewsPerDay != null;
        anySet |= leechThreshold != null;
        anySet |= answerTimeLimitSeconds != null;
        anySet |= maximumIntervalDays != null;
        anySet |= minimumLapseIntervalDays != null;
        anySet |= graduatingGoodDays != null;
        anySet |= graduatingEasyDays != null;
        anySet |= initialEase != null;
        anySet |= easyMultiplier != null;
        anySet |= hardMultiplier != null;
        anySet |= lapseMultiplier != null;
        anySet |= intervalMultiplier != null;
        anySet |= desiredRetention != null;
        anySet |= historicalRetention != null;
        anySet |= newInsertOrder != null;
        anySet |= newGatherOrder != null;
        anySet |= newSortOrder != null;
        anySet |= reviewOrder != null;
        anySet |= newMix != null;
        anySet |= dayLearningMix != null;
        anySet |= leechAction != null;
        anySet |= questionAction != null;
        anySet |= answerAction != null;
        anySet |= easyDaysPercentages != null;
        anySet |= ignoreReviewsBefore != null;
        anySet |= parameterSearch != null;
        anySet |= questionDisplaySeconds != null;
        anySet |= answerDisplaySeconds != null;
        anySet |= disableAutoplay != null;
        anySet |= showTimer != null;
        anySet |= stopTimerOnAnswer != null;
        anySet |= waitForAudio != null;
        anySet |= skipQuestionOnAnswerReplay != null;
        anySet |= buryNew != null;
        anySet |= buryReviews != null;
        anySet |= buryDayLearning != null;
        anySet |= newPerDayMinimum != null;
        if (!anySet) {
            throw new IllegalStateException("At least one setting must be supplied");
        }
    }
}
