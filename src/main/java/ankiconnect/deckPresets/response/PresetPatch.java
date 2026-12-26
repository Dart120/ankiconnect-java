package ankiconnect.deckPresets.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * A partial update to a deck preset's settings; at least one property must be supplied. Only
 * the supplied properties change.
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
