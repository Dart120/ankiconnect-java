package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Objects;

/**
 * The due value of a card's scheduling state: a position in the new queue, a timestamp, or a
 * day offset. Exactly one payload field is set, matching {@code kind}.
 *
 * @param kind which payload field is set
 * @param position the position in the new queue, or {@code null}
 * @param at the due timestamp, or {@code null}
 * @param day the due day offset, or {@code null}
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record Due(DueKind kind, Integer position, Instant at, Integer day) {

    public Due {
        Objects.requireNonNull(kind, "kind must not be null");
        int payloads = (position != null ? 1 : 0) + (at != null ? 1 : 0) + (day != null ? 1 : 0);
        if (payloads != 1) {
            throw new IllegalStateException("Exactly one of position, at, or day must be set");
        }
    }

    /**
     * Creates a position due.
     *
     * @param position the position in the new queue
     */
    public static Due position(int position) {
        return new Due(DueKind.POSITION, position, null, null);
    }

    /**
     * Creates a timestamp due.
     */
    public static Due at(Instant at) {
        return new Due(DueKind.TIMESTAMP, null, at, null);
    }

    /**
     * Creates a day due.
     */
    public static Due day(int day) {
        return new Due(DueKind.DAY, null, null, day);
    }
}