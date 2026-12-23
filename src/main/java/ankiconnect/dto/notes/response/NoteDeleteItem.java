package ankiconnect.dto.notes.response;

import ankiconnect.dto.shared.Ack;
import ankiconnect.dto.shared.ApiError;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NoteDeleteItem(int index, Ack result, ApiError error) {

    public boolean isError() {
        return error != null;
    }
}