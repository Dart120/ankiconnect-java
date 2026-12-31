package ankiconnect.noteTypes.request;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * The nonstructural settings of a note type that {@code noteTypes.update} can change. At least
 * one property must be given.
 *
 * @param name the note type's new name, or {@code null} to leave it unchanged
 * @param css the shared CSS for all of the note type's templates, or {@code null} to leave it
 *            unchanged
 * @param sortField the name of the field used to sort and deduplicate notes, or {@code null}
 *                  to leave it unchanged
 * @param latexHeader the LaTeX document header, or {@code null} to leave it unchanged
 * @param latexFooter the LaTeX document footer, or {@code null} to leave it unchanged
 * @param latexSvg whether LaTeX is rendered to SVG instead of PNG, or {@code null} to leave it
 *                 unchanged
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record NoteTypePatch(String name,
                            String css,
                            String sortField,
                            String latexHeader,
                            String latexFooter,
                            Boolean latexSvg) {

    public NoteTypePatch {
        if (name == null && css == null && sortField == null && latexHeader == null
                && latexFooter == null && latexSvg == null) {
            throw new IllegalStateException("at least one property must be given");
        }
    }

    /**
     * Creates a patch that only renames the note type.
     */
    public static NoteTypePatch rename(String name) {
        return new NoteTypePatch(name, null, null, null, null, null);
    }
}