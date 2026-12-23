package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteCreationItem(int index, NoteCreated result, ApiError error) {

    public boolean isError() {
        return error != null;
    }
}