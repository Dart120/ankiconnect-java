package ankiconnect;

import ankiconnect.dto.shared.ApiError;

public class AnkiConnectException extends RuntimeException {

    private final ApiError apiError;

    public AnkiConnectException(String message) {
        super(message);
        this.apiError = null;
    }

    public AnkiConnectException(String message, Throwable cause) {
        super(message, cause);
        this.apiError = null;
    }

    public AnkiConnectException(ApiError apiError) {
        super("An error was returned from the AnkiConnect API: " + apiError.message() + " (code: " + apiError.code() + ")");
        this.apiError = apiError;
    }

    /** The structured API error, or null if this exception did not originate from an API error response. */
    public ApiError apiError() {
        return apiError;
    }
}