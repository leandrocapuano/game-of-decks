package com.capuano.game.decks.v1.artifact;

public class Card {
    private final String face; // Ace, Deuce, Three, Four, Five, Six, Seven, Eight, Nine, Ten, Jack, Queen, King
    private final String suit; // Spades, Diamonds, Hearts, Clubs

    public Card(String face, String suit) {
        this.face = face;
        this.suit = suit;
    }

    @Override
    public String toString() {
        return face + " of " + suit;
    }
}
