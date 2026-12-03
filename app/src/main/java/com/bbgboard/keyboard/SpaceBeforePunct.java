package com.bbgboard.keyboard;

/** Decides whether a typed sentence mark (. , ! ?) can snap onto the preceding word by removing
 *  the single space that separates them. */
final class SpaceBeforePunct {
    private SpaceBeforePunct() {}

    static boolean isMark(String typed) {
        return ".".equals(typed) || ",".equals(typed) || "!".equals(typed) || "?".equals(typed);
    }

    /** True when the text before the cursor ends with a single space (a word, then exactly one
     *  space), so a typed mark can snap directly onto the preceding word. */
    static boolean canRemoveGeneral(CharSequence before) {
        if (before == null) return false;
        int n = before.length();
        if (n < 2) return false;
        return before.charAt(n - 1) == ' ' && before.charAt(n - 2) != ' ';
    }
}
