package ankiconnect.dto.notes.request;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record NotePatch(Map<String, String> fields, List<String> tags) {

    public static NotePatch ofFields(Map<String, String> fields) {
        return new NotePatch(fields, null);
    }

    public static NotePatch ofTags(List<String> tags) {
        return new NotePatch(null, tags);
    }
}