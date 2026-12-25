package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ConversionMapping;
import ankiconnect.dto.shared.EntitySummary;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * The result of {@code notes.planConversion}: how notes would be converted, without applying it.
 *
 * @param source the source note type
 * @param target the target note type
 * @param fields the field mappings that would be applied
 * @param templates the template mappings that would be applied
 * @param token a token that must be passed to {@code notes.convert} to execute the plan
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ConversionPlan(EntitySummary source,
                             EntitySummary target,
                             List<ConversionMapping> fields,
                             List<ConversionMapping> templates,
                             String token) {
}