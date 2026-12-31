package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The scheduling and display settings of a deck preset. Settings this Anki release does not
 * define are omitted.
 *
 * @param learnStepsMinutes the learning steps, in minutes
 * @param relearnStepsMinutes the relearning (lapse) steps, in minutes
 * @param fsrsParameters4 the legacy 4-parameter FSRS weights, or {@code null} when not applicable
 * @param fsrsParameters5 the 5-parameter FSRS weights, or {@code null} when not applicable
 * @param fsrsParameters6 the 6-parameter FSRS weights, or {@code null} when not applicable
 * @param newPerDay the maximum number of new cards introduced per day
 * @param reviewsPerDay the maximum number of review cards shown per day
 * @param leechThreshold the number of lapses before a card becomes a leech
 * @param answerTimeLimitSeconds the answer time limit, in seconds; 0 for no limit
 * @param maximumIntervalDays the maximum review interval, in days
 * @param minimumLapseIntervalDays the minimum interval applied after a lapse, in days
 * @param graduatingGoodDays the interval, in days, applied when graduating a card with Good
 * @param graduatingEasyDays the interval, in days, applied when graduating a card with Easy
 * @param initialEase the initial SM-2 ease factor
 * @param easyMultiplier the SM-2 ease bonus applied for Easy answers
 * @param hardMultiplier the SM-2 interval multiplier applied for Hard answers
 * @param lapseMultiplier the SM-2 interval multiplier applied after a lapse
 * @param intervalMultiplier the global SM-2 interval multiplier
 * @param desiredRetention the FSRS target retention probability, or {@code null} when not
 *                         applicable
 * @param historicalRetention the retention rate assumed for reviews recorded before FSRS was
 *                            enabled, or {@code null} when not applicable
 * @param newInsertOrder the order new cards are inserted into the new queue
 * @param newGatherOrder the order new cards are gathered from decks
 * @param newSortOrder the order new cards are sorted in within a gather batch
 * @param reviewOrder the order review cards are selected in
 * @param newMix how new cards mix with reviews
 * @param dayLearningMix how day-learning cards mix with reviews
 * @param leechAction the action taken when a card becomes a leech
 * @param questionAction the action taken on the question side when answered
 * @param answerAction the action offered on the answer side after answering
 * @param easyDaysPercentages the per-weekday card-load percentages, Sunday first
 * @param ignoreReviewsBefore reviews before this date are ignored by FSRS, as an ISO-8601
 *                            date, or {@code null} when unset
 * @param parameterSearch the search used to select cards for FSRS parameter optimization
 * @param questionDisplaySeconds how long the question is shown before auto-advancing, in
 *                               seconds; 0 to disable
 * @param answerDisplaySeconds how long the answer is shown before auto-advancing, in seconds;
 *                             0 to disable
 * @param disableAutoplay whether to disable automatic audio playback
 * @param showTimer whether to show the answer timer
 * @param stopTimerOnAnswer whether to stop the answer timer once the answer is shown
 * @param waitForAudio whether to wait for audio to finish before auto-advancing
 * @param skipQuestionOnAnswerReplay whether to skip the question side when replaying audio
 *                                   from the answer side
 * @param buryNew whether to bury sibling new cards
 * @param buryReviews whether to bury sibling review cards
 * @param buryDayLearning whether to bury sibling day-learning cards
 * @param newPerDayMinimum the minimum number of new cards per day guaranteed regardless of
 *                         deck-level limits
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record PresetSettings(List<Double> learnStepsMinutes,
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
}
