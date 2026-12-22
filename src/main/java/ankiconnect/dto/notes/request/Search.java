package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.SessionId;
import ankiconnect.dto.shared.Sort;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Search(String query, Integer limit, String cursor, Sort sort, SessionId session) {

    public Search {
        Objects.requireNonNull(query, "query must not be null");
    }

    public static Search of(String query) {
        return new Search(query, null, null, null, null);
    }
}