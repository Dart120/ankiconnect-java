package ankiconnect.noteTypes.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.util.List;

/**
 * A note type: its fields, templates, and styling, as returned by the endpoints that read or
 * modify note types.
 *
 * @param name the note type's name
 * @param kind the note type's kind
 * @param fields the note type's field definitions, in order
 * @param templates the note type's card templates, in order
 * @param css the shared CSS for all of the note type's templates
 * @param sortField the name of the field used to sort and deduplicate notes
 * @param latexHeader the LaTeX document header used when rendering LaTeX in fields
 * @param latexFooter the LaTeX document footer used when rendering LaTeX in fields
 * @param latexSvg whether LaTeX is rendered to SVG instead of PNG
 * @param id the note type's id
 * @param modifiedAt when the note type was last modified
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteType(String name,
                       NoteTypeKind kind,
                       List<NoteTypeField> fields,
                       List<NoteTypeTemplate> templates,
                       String css,
                       String sortField,
                       String latexHeader,
                       String latexFooter,
                       boolean latexSvg,
                       EntityId id,
                       Instant modifiedAt) {
}