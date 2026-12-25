package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Generic envelope for endpoints that return a list of per-item results
 * ({@code {"items": [...]}}).
 *
 * @param items the per-item results, in request order
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Items<T>(List<T> items) {
}