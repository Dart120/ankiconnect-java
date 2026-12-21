package ankiconnect;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

class AnkiConnectHttpClient {

    private static final Logger log = LoggerFactory.getLogger(AnkiConnectHttpClient.class);

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();


    private final URI host;
    private final String apiKey;
    private final ObjectMapper mapper;

    public AnkiConnectHttpClient(String bindAddress, Integer bindPort, String apiKey) {
        this.host = URI.create("http://" + bindAddress + ":" + bindPort + "/api/v1");
        this.apiKey = apiKey;
        this.mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public <P, R> AnkiConnectResponse<R> request(AnkiConnectRequest<P> body, Class<R> responseType) {
        return execute(body, mapper.getTypeFactory().constructParametricType(AnkiConnectResponse.class, responseType));
    }

    public <P, R> AnkiConnectResponse<R> request(String method, P params, Class<R> responseType) {
        AnkiConnectRequest<P> body = AnkiConnectRequest
                .<P>defaultRequest("2.0", 1, method)
                .withParams(params);
        return request(body, responseType);
    }

    public <P, R> AnkiConnectResponse<R> request(String method, P params, TypeReference<AnkiConnectResponse<R>> responseType) {
        AnkiConnectRequest<P> body = AnkiConnectRequest
                .<P>defaultRequest("2.0", 1, method)
                .withParams(params);
        return execute(body, mapper.getTypeFactory().constructType(responseType));
    }

    private <R> AnkiConnectResponse<R> execute(AnkiConnectRequest<?> body, JavaType fullResponseType) {

        try {
            log.debug("Making {} request to AnkiConnect at {}", body.method(), host);
            var request = HttpRequest.newBuilder(this.host)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                    .build();
            var response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.body() == null) {
                throw new AnkiConnectException("Response body was null");
            }
            return mapper.readValue(response.body(), fullResponseType);
        } catch (InterruptedException e) {
            throw new AnkiConnectException("Could not make request to the AnkiConnect API", e);
        } catch (JsonMappingException e) {
            throw new RuntimeException(e);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
