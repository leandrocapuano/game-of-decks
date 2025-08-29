package com.capuano.game.decks.misc;

import java.security.SecureRandom;

public class SecureRandomTest {
    private static final int SIZE = 10;

    public static void main(String[] args) {
        SecureRandom secureRandom = new SecureRandom();

        for(int index = 0; index < SIZE; index++) {
            int number = secureRandom.nextInt(SIZE);
            System.out.print(number + "\t");
        }
    }
}
