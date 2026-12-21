package ankiconnect.dto.shared;

import java.util.Objects;

public record ConversionMapping(String target, String source) {

    public ConversionMapping {
        Objects.requireNonNull(target, "target must not be null");
    }
}