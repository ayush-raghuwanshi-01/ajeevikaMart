package com.mapit.sup.util;

import java.util.List;

public class WhatsappTemplateUtil {

    private WhatsappTemplateUtil() {}

    public static String applyVariables(String template, List<String> values) {
        String result = template;

        for (int i = 0; i < values.size(); i++) {
            result = result.replace("{{" + (i + 1) + "}}", values.get(i));
        }

        return result;
    }
}
