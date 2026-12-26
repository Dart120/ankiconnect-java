package ankiconnect.editors.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The kind of an open editor.
 */
public enum EditorKind {

    @JsonProperty("add")
    ADD,

    @JsonProperty("note")
    NOTE
}