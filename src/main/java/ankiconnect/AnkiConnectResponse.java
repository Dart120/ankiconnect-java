package ankiconnect;

import ankiconnect.shared.ApiError;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.io.IOException;

/**
 * A JSON-RPC 2.0 response envelope from the AnkiConnect v1 API: exactly one of {@code result}
 * (success) or {@code error} (failure) is present.
 *
 * @param <T> the type of a successful result
 * @param jsonrpc the JSON-RPC version
 * @param id the id of the request this response belongs to
 * @param result the successful result, or {@code null} on error
 * @param error the structured API error, or {@code null} on success
 */
public record AnkiConnectResponse<T>(String jsonrpc, int id, T result,
                                     @JsonDeserialize(using = AnkiConnectResponse.ErrorDeserializer.class) ApiError error) {

    /** Sentinel code for plain-string errors, which carry no structured code. */
    static final int UNKNOWN_ERROR_CODE = -1;

    /**
     * Accepts both the v1 structured error object ({@code {code, message, data}}) and a legacy
     * plain-string error, which is wrapped with {@link #UNKNOWN_ERROR_CODE}.
     */
    static class ErrorDeserializer extends JsonDeserializer<ApiError> {
        @Override
        public ApiError deserialize(JsonParser p, DeserializationContext ctx) throws IOException {
            JsonNode node = p.readValueAsTree();
            if (node.isNull()) {
                return null;
            }
            if (node.isTextual()) {
                return new ApiError(UNKNOWN_ERROR_CODE, node.asText(), null);
            }
            return ctx.readTreeAsValue(node, ApiError.class);
        }
    }
}