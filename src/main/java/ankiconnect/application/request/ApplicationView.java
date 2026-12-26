package ankiconnect.application.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The views the application can navigate to.
 */
public enum ApplicationView {

    @JsonProperty("deckBrowser")
    DECK_BROWSER,

    @JsonProperty("deckOverview")
    DECK_OVERVIEW,

    @JsonProperty("review")
    REVIEW
}