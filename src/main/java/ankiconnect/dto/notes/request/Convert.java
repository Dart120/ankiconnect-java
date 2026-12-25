package ankiconnect.dto.notes.request;

import ankiconnect.dto.shared.ConversionMapping;
import ankiconnect.dto.shared.EntityId;
import ankiconnect.dto.shared.Reference;
import ankiconnect.dto.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Objects;

/**
 * Parameters for {@code notes.convert}: executes a previously planned note conversion.
 *
 * @param ids the notes to convert
 * @param target the target note type
 * @param fields the field mappings from source to target
 * @param templates the template mappings from source to target
 * @param planToken the token returned by {@code notes.planConversion}
 * @param session an optional session id
 */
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