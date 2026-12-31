package ankiconnect.noteTypes.response;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * A field definition of a note type, used both when creating note types and when reading them
 * back. Unset optional properties keep the Anki defaults (for example {@code fontFamily} is
 * {@code Arial} and {@code fontSize} is {@code 20}).
 *
 * @param name the field's name
 * @param fontFamily the editor font family, or {@code null} for the Anki default
 * @param fontSize the editor font size, or {@code null} for the Anki default
 * @param description help text shown for the field in the editor, or {@code null} for none
 * @param sticky whether the field's value carries over to the next new note, or {@code null}
 *               for the Anki default
 * @param rtl whether the field is edited right-to-left, or {@code null} for the Anki default
 * @param plainText whether the field uses the plain-text editor instead of the rich-text
 *                  editor, or {@code null} for the Anki default
 * @param collapsed whether the field is collapsed by default in the editor, or {@code null}
 *                  for the Anki default
 * @param excludeFromSearch whether the field is excluded from default-field search, or
 *                          {@code null} for the Anki default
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