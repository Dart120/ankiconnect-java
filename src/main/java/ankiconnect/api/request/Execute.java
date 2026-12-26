package ankiconnect.api.request;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code api.execute}: run commands sequentially with completion barriers and
 * independent results, continuing after errors.
 *
 * @param commands the commands to run, in order; at most {@value #MAX_COMMANDS}
 */
public record Execute(List<Command> commands) {

    /** The API's maximum number of commands per {@code api.execute} call. */
    public static final int MAX_COMMANDS = 100;

    public Execute {
        Objects.requireNonNull(commands, "commands must not be null");
        if (commands.size() > MAX_COMMANDS) {
            throw new IllegalStateException("At most " + MAX_COMMANDS + " commands can be executed at once");
        }
    }
}