package ankiconnect.editors.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The UI variant of an open editor.
 */
public enum EditorVariant {

    @JsonProperty("legacy")
    LEGACY,

    @JsonProperty("svelte")
    SVELTE,

    @JsonProperty("custom")
    CUSTOM
}