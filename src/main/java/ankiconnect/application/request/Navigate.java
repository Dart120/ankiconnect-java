package ankiconnect.application.request;

import ankiconnect.shared.Reference;
import ankiconnect.shared.SessionId;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Objects;

/**
 * Parameters for {@code application.navigate}: open one of the application's views. A deck is
 * required for {@code deckOverview} and {@code review}, and prohibited for {@code deckBrowser}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Navigate(ApplicationView view, Reference deck, SessionId session) {

    public Navigate {
        Objects.requireNonNull(view, "view must not be null");
        if ((view == ApplicationView.DECK_OVERVIEW || view == ApplicationView.REVIEW) && deck == null) {
            throw new IllegalStateException("A deck is required for " + view);
        }
        if (view == ApplicationView.DECK_BROWSER && deck != null) {
            throw new IllegalStateException("A deck must not be given for deckBrowser");
        }
    }

    /**
     * Creates a request for the deck browser.
     */
    public static Navigate deckBrowser() {
        return new Navigate(ApplicationView.DECK_BROWSER, null, null);
    }

    /**
     * Creates a request for a deck's overview.
     */
    public static Navigate deckOverview(Reference deck) {
        return new Navigate(ApplicationView.DECK_OVERVIEW, deck, null);
    }

    /**
     * Creates a request to review a deck.
     */
    public static Navigate review(Reference deck) {
        return new Navigate(ApplicationView.REVIEW, deck, null);
    }

    public Navigate withSession(SessionId session) {
        return new Navigate(view, deck, session);
    }
}