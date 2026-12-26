package ankiconnect.api;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.api.request.Command;
import ankiconnect.api.request.Execute;
import ankiconnect.api.response.Description;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * The {@code api.*} endpoint group; obtain it via {@link AnkiConnect#api()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #describe()} calls {@code api.describe}.</p>
 */
public class Api extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Api.class);

    public Api(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Describes the API: methods, schema, limits, and runtime capabilities
     * ({@code api.describe}).
     *
     * @return the description of the current runtime
     * @throws AnkiConnectException if the API returns an error
     */
    public Description describe() {
        log.info("Describing API");
        return request("api.describe", Map.of(), Description.class).result();
    }

    /**
     * Runs commands sequentially, with completion barriers and independent results
     * ({@code api.execute}).
     *
     * <p>The batch runs as an operation: poll the returned handle with
     * {@link Operations#getOperation(String)} or wait for completion with
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}. Failed commands
     * do not stop the batch; each item carries its own result or error. Nested
     * {@code api.execute}, {@code application.exit}, and {@code profiles.switch} commands are
     * prohibited.</p>
     *
     * @param params the commands to run, in order
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle execute(Execute params) {
        log.info("Executing {} commands", params.commands().size());
        return request("api.execute", params, OperationHandle.class).result();
    }

    /**
     * Convenience overload of {@link #execute(Execute)} for a bare list of commands.
     *
     * @param commands the commands to run, in order
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle execute(List<Command> commands) {
        return execute(new Execute(commands));
    }
}