package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * One page of a cursor-paginated response.
 *
 * @param <T> the type of the page's elements
 * @param items the page's elements
 * @param nextCursor the cursor for the next page, or {@code null} when exhausted
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Page<T>(List<T> items, String nextCursor) {
}