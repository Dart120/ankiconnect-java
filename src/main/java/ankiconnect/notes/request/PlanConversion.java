package ankiconnect.notes.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code notes.planConversion}: plans a note type conversion without applying it.
 *
 * @param source the note type to convert from
 * @param target the note type to convert to
 * @param session an optional session to pin the request to
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PlanConversion(Reference source, Reference target, SessionId session) {

    public PlanConversion {
        Objects.requireNonNull(source, "source must not be null");
        Objects.requireNonNull(target, "target must not be null");
    }

    public static PlanConversion of(Reference source, Reference target) {
        return new PlanConversion(source, target, null);
    }
}