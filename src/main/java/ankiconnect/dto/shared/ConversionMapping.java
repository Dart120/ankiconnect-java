package ankiconnect.dto.shared;

import java.util.Objects;

/**
 * Maps a field or template from the source note type to the target note type during a note
 * conversion.
 *
 * @param target the field or template name in the target note type
 * @param source the field or template name in the source note type, or {@code null}
 */
public record ConversionMapping(String target, String source) {

    public ConversionMapping {
        Objects.requireNonNull(target, "target must not be null");
    }
}