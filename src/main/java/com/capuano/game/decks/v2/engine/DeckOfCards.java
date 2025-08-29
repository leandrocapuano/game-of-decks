package com.capuano.game.decks.v2.engine;

import com.capuano.game.decks.v2.artifact.Card;
import com.capuano.game.decks.v2.enumeration.Face;
import com.capuano.game.decks.v2.enumeration.Suit;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DeckOfCards {
    private final List<Card> cards;
    private static final int NUMBER_OF_CARDS = 52;
    private int currentCard;

    public DeckOfCards() {
        Card[] deck = new Card[NUMBER_OF_CARDS];
        int count = 0;

        for(Suit suit : Suit.values()) {
            for(Face face : Face.values()) {
                deck[count] = new Card(face, suit);
                count++;
            }
        }

        cards = Arrays.asList(deck);
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card deal() {
        if(currentCard < cards.size()) return cards.get(currentCard++);

        return null;
    }
}
