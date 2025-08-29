package com.capuano.game.decks.v1;

import com.capuano.game.decks.v1.engine.DeckOfCards;

public class  DeckOfCardsTest {
    public static void main(String[] args) {
        DeckOfCards deckOfCards = new DeckOfCards();

        deckOfCards.shuffle();

        for(int index=1; index<=52; index++) {
            System.out.printf("%-19s", deckOfCards.deal());

            if(index % 4 == 0) System.out.println();
        }
    }
}
