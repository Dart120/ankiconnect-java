package ankiconnect.media.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * How a media store handles a filename that already exists.
 */
public enum Collision {

    @JsonProperty("rename")
    RENAME,

    @JsonProperty("replace")
    REPLACE,

    @JsonProperty("error")
    ERROR
}