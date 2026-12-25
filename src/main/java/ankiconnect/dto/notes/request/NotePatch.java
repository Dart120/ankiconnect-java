package ankiconnect.dto.notes.request;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;

/**
 * The changes applied by {@code notes.update}: only the set components are modified.
 *
 * @param fields the new field values, keyed by field name; {@code null} leaves fields unchanged
 * @param tags the new tag list; {@code null} leaves tags unchanged
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record NotePatch(Map<String, String> fields, List<String> tags) {

    public static NotePatch ofFields(Map<String, String> fields) {
        return new NotePatch(fields, null);
    }

    public static NotePatch ofTags(List<String> tags) {
        return new NotePatch(null, tags);
    }
}