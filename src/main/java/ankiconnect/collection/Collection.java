package ankiconnect.collection;

import ankiconnect.AnkiConnect;
import ankiconnect.AnkiConnectException;
import ankiconnect.AnkiConnectHttpClient;
import ankiconnect.EndpointGroup;
import ankiconnect.operations.Operations;
import ankiconnect.collection.request.*;
import ankiconnect.collection.response.IntegrityResult;
import ankiconnect.collection.response.UndoResult;
import ankiconnect.shared.Ack;
import ankiconnect.shared.OperationHandle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code collection.*} endpoint group; obtain it via {@link AnkiConnect#collection()}.
 *
 * <p>Each public method corresponds to one API endpoint and is named after it: for example
 * {@link #refreshCollection(Refresh)} calls {@code collection.refresh}.</p>
 */
public class Collection extends EndpointGroup {

    private static final Logger log = LoggerFactory.getLogger(Collection.class);

    public Collection(AnkiConnectHttpClient client) {
        super(client);
    }

    /**
     * Inspects the active collection and its session ({@code collection.get}).
     *
     * <p>Pass the returned session to subsequent collection methods to pin it; a stale session
     * fails before work.</p>
     *
     * @param params the request, carrying an optional session
     * @throws AnkiConnectException if no collection is open or the API returns an error
     */
    public ankiconnect.shared.Collection getCollection(Get params) {
        log.info("Getting collection");
        return request("collection.get", params, ankiconnect.shared.Collection.class).result();
    }

    /**
     * Convenience overload of {@link #getCollection(Get)}
     * without an explicit session.
     *
     * @throws AnkiConnectException if no collection is open or the API returns an error
     */
    public ankiconnect.shared.Collection getCollection() {
        return getCollection(new Get(null));
    }

    /**
     * Runs one coordinated GUI/background sync ({@code collection.sync}), as an operation.
     *
     * <p>Sync requires configured Anki sync credentials; without them the operation fails with
     * {@code authenticationRequired}. Poll the returned handle with
     * {@link Operations#getOperation(String)} or wait for completion with
     * {@link Operations#waitForOperation(OperationHandle, java.time.Duration)}.</p>
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle syncCollection(Sync params) {
        log.info("Syncing collection");
        return request("collection.sync", params, OperationHandle.class).result();
    }

    /**
     * Convenience overload of {@link #syncCollection(Sync)} with default options.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle syncCollection() {
        return syncCollection(new Sync(null, null));
    }

    /**
     * Refreshes windows, optionally invalidating supported collection caches first
     * ({@code collection.refresh}).
     *
     * <p>Does not close or reopen the collection and does not repair invalid scheduling
     * state.</p>
     *
     * @param params the refresh target and an optional session
     * @return whether anything changed
     * @throws AnkiConnectException if no collection is open or the API returns an error
     */
    public Ack refreshCollection(Refresh params) {
        log.info("Refreshing collection");
        return request("collection.refresh", params, Ack.class).result();
    }

    /**
     * Convenience overload of {@link #refreshCollection(Refresh)} refreshing windows only.
     *
     * @return whether anything changed
     * @throws AnkiConnectException if no collection is open or the API returns an error
     */
    public Ack refreshCollection() {
        return refreshCollection(new Refresh(null, null));
    }

    /**
     * Runs Anki database checks and repairs with normal UI completion
     * ({@code collection.checkIntegrity}), as an operation.
     *
     * <p>Poll the returned handle with {@link Operations#getOperation(String)} or wait for
     * completion with {@link Operations#waitForOperation(OperationHandle, java.time.Duration)};
     * the final result is an {@link IntegrityResult}.</p>
     *
     * @param params the request, carrying an optional session
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle checkIntegrity(CheckIntegrity params) {
        log.info("Checking collection integrity");
        return request("collection.checkIntegrity", params, OperationHandle.class).result();
    }

    /**
     * Convenience overload of {@link #checkIntegrity(CheckIntegrity)} without an explicit
     * session.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle checkIntegrity() {
        return checkIntegrity(new CheckIntegrity(null));
    }

    /**
     * Undoes the current Anki undo entry ({@code collection.undo}), as an operation.
     *
     * <p>Poll the returned handle with {@link Operations#getOperation(String)} or wait for
     * completion with {@link Operations#waitForOperation(OperationHandle, java.time.Duration)};
     * the final result is an {@link UndoResult}.</p>
     *
     * @param params the request, carrying an optional session
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle undoCollection(Undo params) {
        log.info("Undoing collection change");
        return request("collection.undo", params, OperationHandle.class).result();
    }

    /**
     * Convenience overload of {@link #undoCollection(Undo)} without an explicit session.
     *
     * @throws AnkiConnectException if the API returns an error
     */
    public OperationHandle undoCollection() {
        return undoCollection(new Undo(null));
    }
}