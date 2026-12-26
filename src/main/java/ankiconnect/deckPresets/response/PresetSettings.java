package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The scheduling and display settings of a deck preset. Settings this Anki release does not
 * define are omitted.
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
