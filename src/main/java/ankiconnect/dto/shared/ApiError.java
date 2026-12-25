package ankiconnect.dto.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Map;

/**
 * A structured error returned by the AnkiConnect v1 API.
 *
 * <p>Appears both as the top-level {@code error} member of a failed response (see
 * {@link ankiconnect.AnkiConnectException#apiError()}) and inside batch result items.</p>
 *
 * @param code the API's numeric error code
 * @param message a human-readable error message
 * @param data optional structured details, e.g. {@code {"type": "notFound"}}, or {@code null}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiError(int code, String message, Map<String, Object> data) {
}