package ankiconnect.collection.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * The final result of a {@code collection.undo} operation.
 *
 * @param label the label of the undone undo entry
 * @param changed whether the undo changed any data
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record UndoResult(String label, boolean changed) {
}