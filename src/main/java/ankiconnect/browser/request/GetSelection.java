package ankiconnect.browser.request;

import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Parameters for {@code browser.getSelection}: read the browser's selection.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GetSelection(SessionId session) {
}