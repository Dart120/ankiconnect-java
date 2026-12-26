package ankiconnect.noteTypes.response;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * A field definition of a note type, used both when creating note types and when reading them
 * back. Unset optional properties keep the Anki defaults (for example {@code fontFamily} is
 * {@code Arial} and {@code fontSize} is {@code 20}).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record NoteTypeField(String name,
                            String fontFamily,
                            Integer fontSize,
                            String description,
                            Boolean sticky,
                            Boolean rtl,
                            Boolean plainText,
                            Boolean collapsed,
                            Boolean excludeFromSearch) {

    public NoteTypeField {
        if (name == null || name.isEmpty()) {
            throw new IllegalStateException("name cannot be empty");
        }
    }

    /**
     * Creates a field with only a name, leaving every other property at its Anki default.
     */
    public static NoteTypeField of(String name) {
        return new NoteTypeField(name, null, null, null, null, null, null, null, null);
    }
}