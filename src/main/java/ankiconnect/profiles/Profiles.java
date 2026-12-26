package ankiconnect.profiles;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.profiles.request.Switch;
import ankiconnect.profiles.response.Profile;
import ankiconnect.shared.OperationHandle;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * The {@code profiles.*} endpoint group; obtain it via {@link AnkiConnect#profiles()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #listProfiles()} calls {@code profiles.list}.</p>
 */
public class Profiles extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Profiles.class);

    public Profiles(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Lists the existing profiles ({@code profiles.list}).
     *
     * @return all profiles
     * @throws AnkiConnectException if the API returns an error
     */
    public List<Profile> listProfiles() {
        log.info("Listing profiles");
        return request("profiles.list", Map.of(), new TypeReference<AnkiConnectResponse<List<Profile>>>() { }).result();
    }

    /**
     * Returns the active profile ({@code profiles.getActive}).
     *
     * @return the active profile, or {@code null} when no profile is active
     * @throws AnkiConnectException if the API returns an error
     */
    public Profile getActiveProfile() {
        log.info("Getting active profile");
        return request("profiles.getActive", Map.of(), Profile.class).result();
    }

    /**
     * Switches profiles, finishing when the destination collection is ready
     * ({@code profiles.switch}).
     *
     * <p>The switch runs as an operation: poll the returned handle with
     * {@link Operations#getOperation(String)} or wait for completion with
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}. Entity ids
     * belong to a collection, so reacquire them after switching.</p>
     *
     * @param params the profile to switch to
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle switchProfile(Switch params) {
        log.info("Switching to profile {}", params.name());
        return request("profiles.switch", params, OperationHandle.class).result();
    }

    /**
     * Convenience overload of {@link #switchProfile(Switch)} for a bare profile name.
     *
     * @param name the profile to switch to, as returned by {@link #listProfiles()}
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle switchProfile(String name) {
        return switchProfile(new Switch(name));
    }
}