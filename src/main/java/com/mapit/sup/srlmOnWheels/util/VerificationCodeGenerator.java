package com.mapit.sup.srlmOnWheels.util;

import java.security.SecureRandom;

public class VerificationCodeGenerator {


    private static final SecureRandom RANDOM = new SecureRandom();

    private VerificationCodeGenerator() {}

    public static String generate4DigitCode() {
        int number = 1000 + RANDOM.nextInt(9000);
        return String.valueOf(number);
    }

}
