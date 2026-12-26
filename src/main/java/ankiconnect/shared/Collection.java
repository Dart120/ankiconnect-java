package ankiconnect.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The active collection, as the final result of {@code profiles.switch} and as returned by
 * {@code collection.get} (not yet implemented by this client).
 *
 * @param profile the name of the active profile
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Collection(String profile, SessionId session, Scheduler scheduler) {
}