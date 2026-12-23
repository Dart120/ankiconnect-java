package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ConversionMapping;
import ankiconnect.dto.shared.EntitySummary;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ConversionPlan(EntitySummary source,
                             EntitySummary target,
                             List<ConversionMapping> fields,
                             List<ConversionMapping> templates,
                             String token) {
}