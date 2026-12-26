package ankiconnect.noteTypes.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The structural operation one {@code noteTypes.editStructure} edit performs.
 */
public enum StructureEditOp {

    @JsonProperty("addField")
    ADD_FIELD,

    @JsonProperty("updateField")
    UPDATE_FIELD,

    @JsonProperty("moveField")
    MOVE_FIELD,

    @JsonProperty("removeField")
    REMOVE_FIELD,

    @JsonProperty("addTemplate")
    ADD_TEMPLATE,

    @JsonProperty("updateTemplate")
    UPDATE_TEMPLATE,

    @JsonProperty("moveTemplate")
    MOVE_TEMPLATE,

    @JsonProperty("removeTemplate")
    REMOVE_TEMPLATE
}