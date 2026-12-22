package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.ConversionMapping;
import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.Reference;
import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Convert(List<EntityId> ids,
                      Reference target,
                      List<ConversionMapping> fields,
                      List<ConversionMapping> templates,
                      String planToken,
                      SessionId session) {

    public Convert {
        Objects.requireNonNull(ids, "ids must not be null");
        Objects.requireNonNull(target, "target must not be null");
        Objects.requireNonNull(fields, "fields must not be null");
        Objects.requireNonNull(templates, "templates must not be null");
        Objects.requireNonNull(planToken, "planToken must not be null");
    }

    public static Convert of(List<EntityId> ids,
                             Reference target,
                             List<ConversionMapping> fields,
                             List<ConversionMapping> templates,
                             String planToken) {
        return new Convert(ids, target, fields, templates, planToken, null);
    }
}