package com.capuano.game.decks.v2.artifact;

import com.capuano.game.decks.v2.enumeration.Face;
import com.capuano.game.decks.v2.enumeration.Suit;

public class Card {
    private final Face face;
    private final Suit suit;

    public Card(Face face, Suit suit) {
        this.face = face;
        this.suit = suit;
    }

    @Override
    public String toString() {
        return String.format("%s of %s", face, suit);
    }
}
