package ankiconnect.packages;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.packages.request.Export;
import ankiconnect.packages.request.Import;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code packages.*} endpoint group; obtain it via {@link AnkiConnect#packages()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #exportPackage(Export)} calls {@code packages.export}.</p>
 *
 * <p>Both methods run as operations: they return an {@link OperationHandle} whose result is an
 * {@code ExportResult} (export) or an {@code ImportResult} (import).</p>
 */
public class Packages extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Packages.class);

    public Packages(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Exports a deck to an {@code .apkg} file ({@code packages.export}).
     *
     * <p>The operation's result is an {@code ExportResult}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the deck does not exist or the API returns an error
     */
    public OperationHandle exportPackage(Export params) {
        log.info("Exporting deck {} to {}", params.deck(), params.path());
        return request("packages.export", params, OperationHandle.class).result();
    }

    /**
     * Imports an {@code .apkg} file ({@code packages.import}).
     *
     * <p>The operation's result is an {@code ImportResult}; track it via
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the package does not exist or the API returns an error
     */
    public OperationHandle importPackage(Import params) {
        log.info("Importing package {}", params.path());
        return request("packages.import", params, OperationHandle.class).result();
    }
}