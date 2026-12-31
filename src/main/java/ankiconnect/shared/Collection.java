package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The active collection, as the final result of {@code profiles.switch} and as returned by
 * {@code collection.get} (not yet implemented by this client).
 *
 * @param profile the name of the active profile
 * @param session the collection session, pinned for subsequent requests
 * @param scheduler the scheduler the collection uses
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Collection(String profile, SessionId session, Scheduler scheduler) {
}