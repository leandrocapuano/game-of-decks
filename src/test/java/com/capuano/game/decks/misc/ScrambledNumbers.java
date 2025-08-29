package com.capuano.game.decks.misc;

import java.security.SecureRandom;
import java.util.Arrays;

public class ScrambledNumbers {
    private static final int SIZE = 10;

    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();

        int[] numbers = new int[SIZE];
        for (int i = 0; i < SIZE; i++) {
            numbers[i] = i + 1;
        }

        System.out.println("Numbers as sequential: " + Arrays.toString(numbers));

        // Fisher-Yates algorithm, it means shuffle...
        for (int i = numbers.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1); // 0 or 1
            // Changing numbers[i] into numbers[j]
            int temp = numbers[i];
            numbers[i] = numbers[j];
            numbers[j] = temp;
        }

        System.out.println("Scrambled numbers:     " + Arrays.toString(numbers));
    }
}

