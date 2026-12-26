package ankiconnect.noteTypes.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.util.List;

/**
 * A note type: its fields, templates, and styling, as returned by the endpoints that read or
 * modify note types.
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