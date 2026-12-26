package ankiconnect;

import java.time.Duration;

/**
 * Shared helpers for the integration tests.
 */
final class TestSupport {

    /** How long {@link #awaitCollectionReady(AnkiConnect)} waits before giving up. */
    private static final Duration READY_TIMEOUT = Duration.ofMinutes(5);

    private TestSupport() {
    }

    /**
     * Waits until the collection accepts requests.
     *
     * <p>AnkiConnect's HTTP server can come up before Anki has finished its startup background
     * operations. During that window, collection-scoped GUI methods like
     * {@code collection.refresh} are rejected with {@code busy} (1010) while
     * {@code collection.get} still succeeds, so wait until a refresh is admitted.</p>
     *
     * @param client the client to probe with
     * @throws AnkiConnectException if a non-retryable error occurs or the deadline elapses
     */
    static void awaitCollectionReady(AnkiConnect client) {
        long deadline = System.nanoTime() + READY_TIMEOUT.toNanos();
        while (true) {
            try {
                client.collection().refreshCollection();
                return;
            } catch (AnkiConnectException e) {
                var error = e.apiError();
                boolean retryable = error == null
                        || error.code() == 1004  // collectionUnavailable
                        || error.code() == 1010; // busy
                if (!retryable || System.nanoTime() >= deadline) {
                    throw e;
                }
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw e;
                }
            }
        }
    }
}