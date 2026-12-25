package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * A page of entity ids together with a cursor for the next page.
 *
 * @param ids the ids on this page
 * @param nextCursor the cursor to pass to fetch the next page, or {@code null} when there are
 *                   no more pages
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record IdPage(List<EntityId> ids, String nextCursor) {
}
