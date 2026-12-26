package ankiconnect.noteTypes.request;

import ankiconnect.shared.Reference;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * The patch carried by an {@code updateField} or {@code updateTemplate} edit. Field patches use
 * the field properties, template patches the template properties; at least one property must be
 * given. Unset properties are omitted from the request.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Patch(String name,
                    String fontFamily,
                    Integer fontSize,
                    String description,
                    Boolean sticky,
                    Boolean rtl,
                    Boolean plainText,
                    Boolean collapsed,
                    Boolean excludeFromSearch,
                    String questionHtml,
                    String answerHtml,
                    String browserQuestionHtml,
                    String browserAnswerHtml,
                    Reference deck,
                    String browserFontFamily,
                    Integer browserFontSize) {

    public Patch {
        if (name == null && fontFamily == null && fontSize == null && description == null
                && sticky == null && rtl == null && plainText == null && collapsed == null
                && excludeFromSearch == null && questionHtml == null && answerHtml == null
                && browserQuestionHtml == null && browserAnswerHtml == null && deck == null
                && browserFontFamily == null && browserFontSize == null) {
            throw new IllegalStateException("at least one property must be given");
        }
    }

    /**
     * Creates a patch that only renames the field or template.
     */
    public static Patch rename(String name) {
        return new Patch(name, null, null, null, null, null, null, null, null, null, null, null,
                null, null, null, null);
    }

    /**
     * Creates a patch that only changes the font family and size of a field.
     */
    public static Patch font(String fontFamily, Integer fontSize) {
        return new Patch(null, fontFamily, fontSize, null, null, null, null, null, null, null,
                null, null, null, null, null, null);
    }

    /**
     * Creates a patch that only changes the question HTML of a template.
     */
    public static Patch questionHtml(String questionHtml) {
        return new Patch(null, null, null, null, null, null, null, null, null, questionHtml, null,
                null, null, null, null, null);
    }

    /**
     * Creates a patch that only changes the answer HTML of a template.
     */
    public static Patch answerHtml(String answerHtml) {
        return new Patch(null, null, null, null, null, null, null, null, null, null, answerHtml,
                null, null, null, null, null);
    }
}