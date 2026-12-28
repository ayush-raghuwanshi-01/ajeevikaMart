package com.mapit.sup.util;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public final class SanctionOrderAmountUtil {

    private static final BigDecimal ONE_PAISE = new BigDecimal("0.01");

    private SanctionOrderAmountUtil() {
    }

    /**
     * Splits total amount across members in 2 decimals.
     * Values remain practically equal and final sum is exact.
     */
    public static List<BigDecimal> splitEqually(BigDecimal totalAmount, int membersCount) {
        if (membersCount <= 0) {
            throw new IllegalArgumentException("Members count must be greater than zero");
        }
        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Total amount must be greater than zero");
        }

        BigDecimal normalizedTotal = totalAmount.setScale(2, RoundingMode.HALF_UP);
        BigDecimal baseAmount = normalizedTotal.divide(BigDecimal.valueOf(membersCount), 2, RoundingMode.DOWN);
        BigDecimal distributed = baseAmount.multiply(BigDecimal.valueOf(membersCount));
        int remainingPaise = normalizedTotal.subtract(distributed)
                .movePointRight(2)
                .setScale(0, RoundingMode.HALF_UP)
                .intValue();

        List<BigDecimal> result = new ArrayList<>();
        for (int i = 0; i < membersCount; i++) {
            BigDecimal amount = baseAmount;
            if (remainingPaise > 0) {
                amount = amount.add(ONE_PAISE);
                remainingPaise--;
            }
            result.add(amount);
        }
        return result;
    }
}

