package ankiconnect.noteTypes.response;

import ankiconnect.shared.Reference;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * A template definition of a note type, used both when creating note types and when reading them
 * back. Unset optional properties keep the Anki defaults.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record NoteTypeTemplate(String name,
                               String questionHtml,
                               String answerHtml,
                               String browserQuestionHtml,
                               String browserAnswerHtml,
                               Reference deck,
                               String browserFontFamily,
                               Integer browserFontSize) {

    public NoteTypeTemplate {
        if (name == null || name.isEmpty()) {
            throw new IllegalStateException("name cannot be empty");
        }
        if (questionHtml == null) {
            throw new IllegalStateException("questionHtml must not be null");
        }
        if (answerHtml == null) {
            throw new IllegalStateException("answerHtml must not be null");
        }
    }

    /**
     * Creates a template with only its required properties.
     */
    public static NoteTypeTemplate of(String name, String questionHtml, String answerHtml) {
        return new NoteTypeTemplate(name, questionHtml, answerHtml, null, null, null, null, null);
    }
}