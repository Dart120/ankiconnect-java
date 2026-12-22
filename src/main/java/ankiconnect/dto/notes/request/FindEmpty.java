package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record FindEmpty(String criterion, String query, Integer limit, String cursor, SessionId session) {

    public FindEmpty {
        Objects.requireNonNull(criterion, "criterion must not be null");
    }

    public static FindEmpty of(String criterion) {
        return new FindEmpty(criterion, null, null, null, null);
    }
}