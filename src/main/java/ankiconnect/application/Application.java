package ankiconnect.application;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.AnkiConnectResponse;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.application.request.ImportFile;
import ankiconnect.application.request.Navigate;
import ankiconnect.application.response.ExitResult;
import ankiconnect.shared.Ack;
import ankiconnect.shared.ImportResult;
import ankiconnect.shared.OperationHandle;
import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * The {@code application.*} endpoint group; obtain it via {@link AnkiConnect#application()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #navigateToView(Navigate)} calls {@code application.navigate}.</p>
 *
 * <p>This group drives Anki's GUI, so it has unit tests only, not integration tests: the
 * endpoints mutate shared window state, complete on Qt's event loop rather than on a promise,
 * and only behave predictably while a GUI session is active. The library-side risk here —
 * request validation, DTO shape, and wiring — is covered by the unit tests.</p>
 *
 * <p>{@code navigate} and {@code importFile} run as operations: they return an
 * {@link OperationHandle} to track via {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
 */
public class Application extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Application.class);

    public Application(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Shuts Anki down ({@code application.exit}).
     *
     * <p>The connection usually drops before the response arrives, since Anki terminates as it
     * answers.</p>
     *
     * @throws AnkiConnectException if the transport or API fails before shutdown
     */
    public ExitResult exitApplication() {
        log.info("Exiting the application");
        return request("application.exit", Map.of(), ExitResult.class).result();
    }

    /**
     * Imports a file ({@code application.importFile}).
     *
     * <p>The operation's result is an {@code ImportResult}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}. Omitting the path opens the native file picker.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle importFile(ImportFile params) {
        log.info("Importing file {}", params.path());
        return request("application.importFile", params, OperationHandle.class).result();
    }

    /**
     * Opens one of the application's views ({@code application.navigate}).
     *
     * <p>The operation's result is an {@link Ack}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle navigateToView(Navigate params) {
        log.info("Navigating to {}", params.view());
        return request("application.navigate", params, OperationHandle.class).result();
    }
}