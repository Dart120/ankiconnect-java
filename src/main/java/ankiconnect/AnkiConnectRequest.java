package ankiconnect;

import java.util.Objects;

/**
 * A JSON-RPC 2.0 request envelope sent to the AnkiConnect v1 API.
 *
 * @param jsonrpc the JSON-RPC version, always {@code "2.0"}
 * @param id the request id; currently always {@code 1}
 * @param method the API method to call, e.g. {@code "notes.search"}
 * @param params the method-specific parameters, sent as the {@code params} member
 */
record AnkiConnectRequest<T>(String jsonrpc, int id, String method, T params) {

    public AnkiConnectRequest {
        Objects.requireNonNull(jsonrpc, "jsonrpc must not be null");
        Objects.requireNonNull(method, "method must not be null");
    }

    public static <T> AnkiConnectRequest<T> defaultRequest(String jsonrpc, int id, String action) {
        return new AnkiConnectRequest<>(jsonrpc, id, action, null);
    }

    public AnkiConnectRequest<T> withJsonrpc(String jsonrpc) {
        return new AnkiConnectRequest<>(jsonrpc, id, method, params);
    }

    public AnkiConnectRequest<T> withId(int id) {
        return new AnkiConnectRequest<>(jsonrpc, id, method, params);
    }

    public AnkiConnectRequest<T> withAction(String action) {
        return new AnkiConnectRequest<>(jsonrpc, id, action, params);
    }

    public AnkiConnectRequest<T> withParams(T params) {
        return new AnkiConnectRequest<>(jsonrpc, id, method, params);
    }
}
