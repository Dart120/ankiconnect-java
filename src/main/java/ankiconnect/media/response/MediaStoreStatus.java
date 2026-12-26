package ankiconnect.media.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The outcome of a media store.
 */
public enum MediaStoreStatus {

    @JsonProperty("stored")
    STORED,

    @JsonProperty("skipped")
    SKIPPED
}