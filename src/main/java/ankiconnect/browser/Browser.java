package ankiconnect.browser;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.browser.request.GetSelection;
import ankiconnect.browser.request.Open;
import ankiconnect.browser.request.Select;
import ankiconnect.browser.response.BrowserState;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code browser.*} endpoint group; obtain it via {@link AnkiConnect#browser()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #openBrowser(Open)} calls {@code browser.open}.</p>
 *
 * <p>This group drives Anki's GUI, so it has unit tests only, not integration tests: the
 * endpoints mutate shared window state, complete on Qt's event loop rather than on a promise,
 * and only behave predictably while a GUI session is active. The library-side risk here —
 * request validation, DTO shape, and wiring — is covered by the unit tests.</p>
 *
 * <p>{@code open} and {@code select} run as operations: they return an {@link OperationHandle}
 * whose result is a {@link BrowserState}.</p>
 */
public class Browser extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Browser.class);

    public Browser(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Reads the browser's selection ({@code browser.getSelection}).
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public BrowserState getBrowserSelection() {
        log.info("Getting browser selection");
        return request("browser.getSelection", new GetSelection(null), BrowserState.class).result();
    }

    /**
     * Opens the card browser ({@code browser.open}).
     *
     * <p>The operation's result is a {@link BrowserState}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle openBrowser(Open params) {
        log.info("Opening the browser");
        return request("browser.open", params, OperationHandle.class).result();
    }

    /**
     * Selects cards or notes in the browser ({@code browser.select}).
     *
     * <p>The operation's result is a {@link BrowserState}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}. Selecting does not open a closed browser.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle selectInBrowser(Select params) {
        log.info("Selecting in the browser");
        return request("browser.select", params, OperationHandle.class).result();
    }
}