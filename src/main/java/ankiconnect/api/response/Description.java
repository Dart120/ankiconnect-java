package ankiconnect.api.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

/**
 * The result of {@code api.describe}: the runtime's methods, schema, and limits.
 *
 * @param apiMajor the major API version, always {@code 1}
 * @param ankiVersion the Anki version serving the API
 * @param schema the machine-readable API schema, as free-form JSON
 * @param methods the methods and their availability in the current runtime
 * @param limits the runtime's request and batch limits
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Description(int apiMajor,
                          String ankiVersion,
                          JsonNode schema,
                          List<MethodDescription> methods,
                          Limits limits) {
}