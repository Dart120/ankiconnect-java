package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteValidationItem(int index, Validation result, ApiError error) {

    public boolean isError() {
        return error != null;
    }
}