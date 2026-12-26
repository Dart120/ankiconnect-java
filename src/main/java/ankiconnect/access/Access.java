package ankiconnect.access;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.access.response.Permission;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * The {@code access.*} endpoint group; obtain it via {@link AnkiConnect#access()}.
 */
public class Access extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Access.class);

    public Access(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Requests access permission for the origin of the request
     * ({@code access.requestPermission}).
     *
     * <p>A permission decision is required before other methods become available to that
     * origin.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public Permission requestPermission() {
        log.info("Requesting access permission");
        return request("access.requestPermission", Map.of(), Permission.class).result();
    }
}