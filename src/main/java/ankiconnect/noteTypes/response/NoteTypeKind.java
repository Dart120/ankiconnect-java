package ankiconnect.noteTypes.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The kind of a note type.
 */
public enum NoteTypeKind {

    @JsonProperty("normal")
    NORMAL,

    @JsonProperty("cloze")
    CLOZE
}