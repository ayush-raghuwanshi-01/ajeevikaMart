/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mapit.sup.util;

public final class ReplaceSubstring {

    /**
     *  Simplest in Java 1.5, using the replace method, which
     *  takes CharSequence objects.
     */
    public static String replace15(String aInput, String aOldPattern, String aNewPattern) {
        return aInput.replace(aOldPattern, aNewPattern);
    }

    /**
     * Not quite as simple in Java 1.4. The replaceAll method works,
     * but requires more care, since it uses regular expressions, which
     * may contain special characters.
     */
    public static String replace14(String aInput, String aOldPattern, String aNewPattern) {

        /*
         * The replaceAll method is a bit dangerous to use.
         * The aOldPattern is converted into a regular expression.
         * Thus, if aOldPattern may contain characters which have
         * special meaning to regular expressions, then they must
         * be 'escaped' before being passed to replaceAll. It is
         * easy to forget to do this.
         *
         * In addition, aNewPattern treats '$' as special characters
         * as well: they refer to 'back references'.
         */
        return aInput.replaceAll(aOldPattern, aNewPattern);
        /*
        Here is an alternative implementation using Pattern and Matcher,
        which is preferred when the same pattern is used repeatedly
        final Pattern pattern = Pattern.compile( aOldPattern );
        final Matcher matcher = pattern.matcher( aInput );
        return matcher.replaceAll( aNewPattern );
         */
    }

    /**
     * If Java 1.4 is unavailable, the following technique may be used.
     *
     * @param aInput is the original String which may contain substring aOldPattern
     * @param aOldPattern is the non-empty substring which is to be replaced
     * @param aNewPattern is the replacement for aOldPattern
     */
    public static String replaceOld(final String aInput, final String aOldPattern, final String aNewPattern) {
        if (aOldPattern.equals("")) {
            throw new IllegalArgumentException("Old pattern must have content.");
        }

        final StringBuffer result = new StringBuffer();
        //startIdx and idxOld delimit various chunks of aInput; these
        //chunks always end where aOldPattern begins
        int startIdx = 0;
        int idxOld = 0;
        while ((idxOld = aInput.indexOf(aOldPattern, startIdx)) >= 0) {
            //grab a part of aInput which does not include aOldPattern
            result.append(aInput.substring(startIdx, idxOld));
            //add aNewPattern to take place of aOldPattern
            result.append(aNewPattern);

            //reset the startIdx to just after the current match, to see
            //if there are any further matches
            startIdx = idxOld + aOldPattern.length();
        }
        //the final chunk will go to the end of aInput
        result.append(aInput.substring(startIdx));
        return result.toString();
    }

    public static String replaceStringWithLength(String aInput, String startPattern, String endPattern, String newPattern) {
        while (aInput.contains(startPattern) && aInput.contains(endPattern)) {
            String subStr = aInput.substring(aInput.indexOf(startPattern), aInput.indexOf(endPattern) + endPattern.length());
            aInput = aInput.replace(subStr, newPattern);
        }
        return aInput;
    }

    public static String replaceInvalidStringFromHtml(String str) {
//        str = replaceStringWithLength(str, "<!--extraStart-->", "<!--extraEnd-->", "");
        str = replaceStringWithLength(str, "<script ", "</script>", "");
        str = replaceStringWithLength(str, "<a ", "</a>", "");
        str = replace15(str, "&nbsp;", " ");
        str = replace15(str, "<br>", "<br/>");
        str = replace15(str, "&", "&amp;");
        str = replace15(str, " lt;", " &lt;");
        str = replace15(str, "<hr>", "<hr/>");
        str = replace15(str, "<img>", "<img/>");
        str = replace15(str, " </img>", "<img/>");
        str = replace15(str, " alt=\"Photo\">", " alt=\"Photo\"/>");
        str = replace15(str, " \"2Q==\"\">", " \"2Q==\"/>");
        str= replace15(str,"<img alt=\"MP LUN\"  th:src=\"@{/img/mplunlogo.jpg}\" width=\"50\">","<img alt=\"MP LUN\"  th:src=\"@{/img/mplunlogo.jpg}\" width=\"50\"/>");
        
        return str;
    }
}
