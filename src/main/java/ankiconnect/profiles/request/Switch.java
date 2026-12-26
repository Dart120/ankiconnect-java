package ankiconnect.profiles.request;

import java.util.Objects;

/**
 * Parameters for {@code profiles.switch}: switch to another profile.
 *
 * @param name the name of the profile to switch to, as returned by {@code profiles.list}
 */
public record Switch(String name) {

    public Switch {
        Objects.requireNonNull(name, "name must not be null");
        if (name.isEmpty()) {
            throw new IllegalStateException("Profile name cannot be empty");
        }
    }
}