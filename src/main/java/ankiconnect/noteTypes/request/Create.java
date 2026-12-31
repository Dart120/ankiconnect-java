package ankiconnect.noteTypes.request;

import ankiconnect.noteTypes.response.NoteTypeField;
import ankiconnect.noteTypes.response.NoteTypeKind;
import ankiconnect.noteTypes.response.NoteTypeTemplate;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code noteTypes.create}: create a normal or cloze note type with at least one
 * field and one template. Field and template names must be unique by Anki's own comparison
 * (Unicode NFC-normalized and case-insensitive); repeats fail with {@code validationFailed}.
 *
 * @param name the note type's name
 * @param kind the note type's kind, or {@code null} for the API default (normal)
 * @param fields the note type's field definitions, in order
 * @param templates the note type's card templates, in order
 * @param css the shared CSS for all of the note type's templates, or {@code null} for none
 * @param sortField the name of the field used to sort and deduplicate notes, or {@code null}
 *                  for the first field
 * @param latexHeader the LaTeX document header, or {@code null} for the Anki default
 * @param latexFooter the LaTeX document footer, or {@code null} for the Anki default
 * @param latexSvg whether LaTeX is rendered to SVG instead of PNG, or {@code null} for the API
 *                 default
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Create(String name,
                     NoteTypeKind kind,
                     List<NoteTypeField> fields,
                     List<NoteTypeTemplate> templates,
                     String css,
                     String sortField,
                     String latexHeader,
                     String latexFooter,
                     Boolean latexSvg,
                     SessionId session) {

    public Create {
        if (name == null || name.isEmpty()) {
            throw new IllegalStateException("name cannot be empty");
        }
        Objects.requireNonNull(fields, "fields must not be null");
        if (fields.isEmpty()) {
            throw new IllegalStateException("fields cannot be empty");
        }
        Objects.requireNonNull(templates, "templates must not be null");
        if (templates.isEmpty()) {
            throw new IllegalStateException("templates cannot be empty");
        }
    }

    /**
     * Creates a normal note type request with only its required properties.
     */
    public static Create of(String name, List<NoteTypeField> fields,
                            List<NoteTypeTemplate> templates) {
        return new Create(name, null, fields, templates, null, null, null, null, null, null);
    }

    public Create withSession(SessionId session) {
        return new Create(name, kind, fields, templates, css, sortField, latexHeader, latexFooter,
                latexSvg, session);
    }
}