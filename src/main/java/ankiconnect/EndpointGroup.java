package ankiconnect;

import com.fasterxml.jackson.core.type.TypeReference;

/**
 * Base class for the endpoint group classes (see {@link AnkiConnect}), holding the shared HTTP
 * client and the request helpers that unwrap responses and throw on top-level API errors.
 */
public abstract class EndpointGroup {

    protected final AnkiConnectHttpClient client;

    public EndpointGroup(AnkiConnectHttpClient client) {
        this.client = client;
    }

    /**
     * Sends a request with a plain result type and throws on top-level API errors.
     */
    protected <P, R> AnkiConnectResponse<R> request(String method, P params, Class<R> responseType) {
        AnkiConnectResponse<R> response = client.request(method, params, responseType);
        if (response.error() != null) {
            throw new AnkiConnectException(response.error());
        }
        return response;
    }

    /**
     * Sends a request with a generic result type (via {@link TypeReference}) and throws on
     * top-level API errors.
     */
    protected <P, R> AnkiConnectResponse<R> request(String method, P params, TypeReference<AnkiConnectResponse<R>> responseType) {
        AnkiConnectResponse<R> response = client.request(method, params, responseType);
        if (response.error() != null) {
            throw new AnkiConnectException(response.error());
        }
        return response;
    }
}