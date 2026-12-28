package com.mapit.sup.util;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import com.mapit.sup.trade.dto.ShgMemberBankDetailsDto;
import com.mapit.sup.trade.dto.ShgPaymentDetailsReportDto;

public final class SanctionOrderValidationUtil {

    private static final Pattern IFSC_PATTERN = Pattern.compile("^[A-Z]{4}0[A-Z0-9]{6}$");
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[0-9]{10}$");
    private static final Pattern SAFE_NAME_PATTERN = Pattern.compile("^[A-Za-z0-9 .,'()/\\-]{1,100}$");

    private SanctionOrderValidationUtil() {
    }

    public static List<String> validateOrderItem(ShgPaymentDetailsReportDto dto) {
        List<String> errors = new ArrayList<>();

        if (dto == null) {
            errors.add("Order item details are missing");
            return errors;
        }
        if (Boolean.TRUE.equals(dto.getCancelled())) {
            errors.add("Cancelled order item cannot be sanctioned");
        }
        if (Boolean.TRUE.equals(dto.getSanctioned())) {
            errors.add("Order item is already sanctioned");
        }
        if (dto.getOrderItemId() == null) {
            errors.add("Order item id is missing");
        }
        if (dto.getOrderId() == null) {
            errors.add("Order id is missing");
        }
        if (dto.getQuantity() == null || dto.getQuantity() <= 0) {
            errors.add("Quantity must be greater than zero");
        }
        if (dto.getPriceMrp() == null || dto.getPriceMrp().compareTo(BigDecimal.ZERO) <= 0) {
            errors.add("Payable rate must be greater than zero");
        }
        if (dto.getMemberBankDetailsDtoList() == null || dto.getMemberBankDetailsDtoList().isEmpty()) {
            errors.add("No member bank details found");
        }
        return errors;
    }

    public static List<String> validateMember(ShgMemberBankDetailsDto member) {
        List<String> errors = new ArrayList<>();

        if (isBlank(member.getShgMemberCode())) {
            errors.add("Member code is missing");
        }
        if (isBlank(member.getMemberName())) {
            errors.add("Member name is missing");
        } else if (!SAFE_NAME_PATTERN.matcher(member.getMemberName().trim()).matches()) {
            errors.add("Member name contains unsupported characters");
        }
        if (isBlank(member.getAccountNumber())) {
            errors.add("Account number is missing");
        }
        if (isBlank(member.getIfscCode())) {
            errors.add("IFSC code is missing");
        } else if (!IFSC_PATTERN.matcher(member.getIfscCode().trim().toUpperCase(Locale.ROOT)).matches()) {
            errors.add("IFSC code format is invalid");
        }
        if (!isBlank(member.getMobileNo()) && !MOBILE_PATTERN.matcher(member.getMobileNo().trim()).matches()) {
            errors.add("Mobile number must be 10 digits");
        }
        return errors;
    }

    public static String normalizeIfsc(String value) {
        return value == null ? null : value.trim().toUpperCase(Locale.ROOT);
    }

    public static String sanitizeName(String value) {
        return value == null ? null : value.trim().replaceAll("\\s+", " ");
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}

