package com.capuano.game.decks.v1.engine;

import com.capuano.game.decks.v1.artifact.Card;

import java.security.SecureRandom;

public class DeckOfCards {
    private Card[] deck;
    private int currentCard;
    private static final int NUMBER_OF_CARDS = 52;
    private final SecureRandom secureRandom = new SecureRandom();

    public DeckOfCards() {
        currentCard = 0;

        String[] faces = {"Ace", "Deuce", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};
        String[] suits = {"Spades", "Diamonds", "Hearts", "Clubs"};

        deck = new Card[NUMBER_OF_CARDS];

        for (int index = 0; index < deck.length; index++)
            deck[index] = new Card(faces[index % 13], suits[index / 13]);
    }

    public void shuffle() {
        currentCard = 0;

        for (int x = 0; x < deck.length; x++) {
            int y = secureRandom.nextInt(NUMBER_OF_CARDS);

            Card temp = deck[x];
            deck[x] = deck[y];
            deck[y] = temp;
        }
    }

    public Card deal() {
        if(currentCard < deck.length) return deck[currentCard++];

        return null;
    }
}
