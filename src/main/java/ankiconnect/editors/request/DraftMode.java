package ankiconnect.editors.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * How an {@link EditorPatch} applies to a draft's tags.
 */
public enum DraftMode {

    @JsonProperty("replace")
    REPLACE,

    @JsonProperty("append")
    APPEND
}