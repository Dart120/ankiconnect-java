package ankiconnect.reviews.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The membership of a card in a deck: its current deck or its home deck.
 */
public enum Membership {

    @JsonProperty("current")
    CURRENT,

    @JsonProperty("home")
    HOME
}