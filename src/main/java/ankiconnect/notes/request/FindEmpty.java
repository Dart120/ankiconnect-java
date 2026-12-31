package ankiconnect.notes.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code notes.findEmpty}: finds notes matching an "empty" criterion.
 *
 * @param criterion which emptiness to look for, e.g. {@code "noCards"}
 * @param query an optional Anki search query to narrow the results
 * @param limit the maximum number of ids to return; {@code null} applies the API default
 * @param cursor a pagination cursor from a previous page; {@code null} for the first page
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record FindEmpty(String criterion, String query, Integer limit, String cursor, SessionId session) {

    public FindEmpty {
        Objects.requireNonNull(criterion, "criterion must not be null");
    }

    public static FindEmpty of(String criterion) {
        return new FindEmpty(criterion, null, null, null, null);
    }
}