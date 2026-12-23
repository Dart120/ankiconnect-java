package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteGetItem(int index, Note result, ApiError error) {

    public boolean isError() {
        return error != null;
    }
}