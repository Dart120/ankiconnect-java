package ankiconnect.noteTypes.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The fields referenced by one template's question and answer HTML, as returned by
 * {@code noteTypes.getTemplateUsage}. Fields appear once, in first-reference order.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record TemplateUsage(String templateName,
                            List<String> questionFields,
                            List<String> answerFields) {
}