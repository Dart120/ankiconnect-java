package ankiconnect.profiles.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * An Anki profile.
 *
 * @param name the profile name, e.g. {@code "User 1"}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Profile(String name) {
}