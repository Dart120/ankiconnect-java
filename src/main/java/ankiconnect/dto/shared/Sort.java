package ankiconnect.dto.shared;

import java.util.Objects;

/**
 * A sort order for paginated results.
 *
 * @param column the column to sort by
 * @param direction {@code "ascending"} or {@code "descending"}
 */
public record Sort(String column, String direction) {

    public Sort {
        Objects.requireNonNull(column, "column must not be null");
        Objects.requireNonNull(direction, "direction must not be null");
    }

    public static Sort ascending(String column) {
        return new Sort(column, "ascending");
    }

    public static Sort descending(String column) {
        return new Sort(column, "descending");
    }
}