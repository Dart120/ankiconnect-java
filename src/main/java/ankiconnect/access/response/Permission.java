package ankiconnect.access.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The result of {@code access.requestPermission}.
 *
 * @param permission whether access was granted or denied
 * @param requireApiKey whether an API key is required
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Permission(PermissionStatus permission, boolean requireApiKey) {
}