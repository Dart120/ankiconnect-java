package ankiconnect.access.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The access permission of an origin.
 */
public enum PermissionStatus {

    /** The origin may use the API. */
    @JsonProperty("granted")
    GRANTED,

    /** The origin may not use the API. */
    @JsonProperty("denied")
    DENIED
}