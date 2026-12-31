package ankiconnect.cards.response;

import ankiconnect.shared.EntityId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A rendered card, the result of {@code cards.render}.
 *
 * @param cardId the rendered card
 * @param questionHtml the rendered question HTML
 * @param answerHtml the rendered answer HTML
 * @param css the card's CSS
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record RenderedCard(EntityId cardId, String questionHtml, String answerHtml, String css) {
}