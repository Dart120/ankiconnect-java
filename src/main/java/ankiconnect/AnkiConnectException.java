package ankiconnect;

import ankiconnect.dto.shared.ApiError;

/**
 * Thrown when a call to the AnkiConnect API fails.
 *
 * <p>Two origins:</p>
 * <ul>
 *   <li>The API returned an error response — the structured {@link ApiError} is available via
 *       {@link #apiError()}.</li>
 *   <li>The request could not be completed (transport failure, interruption, serialization) —
 *       {@link #apiError()} is {@code null} and the cause is attached where applicable.</li>
 * </ul>
 */
public class AnkiConnectException extends RuntimeException {

    private final ApiError apiError;

    /**
     * @param message the error detail
     */
    public AnkiConnectException(String message) {
        super(message);
        this.apiError = null;
    }

    /**
     * @param message the error detail
     * @param cause the underlying failure
     */
    public AnkiConnectException(String message, Throwable cause) {
        super(message, cause);
        this.apiError = null;
    }

    /**
     * Creates an exception for an API error response.
     *
     * @param apiError the structured error returned by the API
     */
    public AnkiConnectException(ApiError apiError) {
        super("An error was returned from the AnkiConnect API: " + apiError.message() + " (code: " + apiError.code() + ")");
        this.apiError = apiError;
    }

    /** The structured API error, or null if this exception did not originate from an API error response. */
    public ApiError apiError() {
        return apiError;
    }
}