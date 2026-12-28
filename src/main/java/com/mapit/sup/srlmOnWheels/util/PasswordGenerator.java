package com.mapit.sup.srlmOnWheels.util;

import java.security.SecureRandom;

public class PasswordGenerator {

    // Character sets
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL_CHARACTERS = "@";

    // Combined characters
    private static final String ALL_CHARACTERS =
            UPPERCASE + LOWERCASE + DIGITS + SPECIAL_CHARACTERS;

    // Secure random generator
    private static final SecureRandom RANDOM = new SecureRandom();

    // Fixed password length
    private static final int PASSWORD_LENGTH = 8;

    /**
     * Generates a secure random password of length 8.
     *
     * @return generated password
     */
    public static String generatePassword() {
        StringBuilder password = new StringBuilder(PASSWORD_LENGTH);

        // Ensure at least one character from each category
        password.append(getRandomChar(UPPERCASE));
        password.append(getRandomChar(LOWERCASE));
        password.append(getRandomChar(DIGITS));
        password.append(getRandomChar(SPECIAL_CHARACTERS));

        // Fill remaining length with random characters
        for (int i = 4; i < PASSWORD_LENGTH; i++) {
            password.append(getRandomChar(ALL_CHARACTERS));
        }

        // Shuffle the password to avoid predictable patterns
        return shuffle(password.toString());
    }

    /**
     * Returns a random character from the given set.
     */
    private static char getRandomChar(String characters) {
        return characters.charAt(RANDOM.nextInt(characters.length()));
    }

    /**
     * Shuffles the characters to enhance randomness.
     */
    private static String shuffle(String input) {
        char[] chars = input.toCharArray();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }
}