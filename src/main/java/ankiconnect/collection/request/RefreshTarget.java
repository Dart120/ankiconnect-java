package ankiconnect.collection.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * What {@code collection.refresh} refreshes.
 */
public enum RefreshTarget {

    /** Refresh windows only; the API default. */
    @JsonProperty("windows")
    WINDOWS,

    /** Invalidate supported collection caches first, then refresh windows. */
    @JsonProperty("cachesAndWindows")
    CACHES_AND_WINDOWS
}