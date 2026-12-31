package ankiconnect.scheduling.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code scheduling.answerMany}: answer several cards in one request.
 *
 * @param answers the per-card answers
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AnswerMany(List<Answer> answers, SessionId session) {

    public AnswerMany {
        Objects.requireNonNull(answers, "answers must not be null");
    }

    /**
     * Creates a request without a session.
     */
    public static AnswerMany of(List<Answer> answers) {
        return new AnswerMany(answers, null);
    }

    public AnswerMany withSession(SessionId session) {
        return new AnswerMany(answers, session);
    }
}