package ankiconnect;

import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.io.IOException;

record AnkiConnectResponse<T>(String jsonrpc, int id, T result,
                               @JsonDeserialize(using = AnkiConnectResponse.ErrorDeserializer.class) ApiError error) {

    /** Sentinel code for plain-string errors, which carry no structured code. */
    static final int UNKNOWN_ERROR_CODE = -1;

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