
package com.bank.util;

public final class Validator {

    private Validator() {
        // Prevent object creation
    }

    // 1. Check whether String is null or empty
    public static boolean isNotEmpty(String s) {

        if (s == null || s.trim().length() == 0) {
            return false;
        }

        return true;
    }

    // 2. Validate name
    public static boolean isValidName(String s) {

        if (!isNotEmpty(s)) {
            return false;
        }

        s = s.trim();

        if (s.length() < 3 || s.length() > 40) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (!Character.isLetter(ch) && ch != ' ') {
                return false;
            }
        }

        return true;
    }

    // 3. Validate phone number
    public static boolean isValidPhone(String s) {

        if (s == null || s.length() != 10) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {

            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // 4. Validate pincode
    public static boolean isValidPincode(String s) {

        if (s == null || s.length() != 6) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {

            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // 5. Validate email
    public static boolean isValidEmail(String s) {
        if (s == null) {
            return false;
        }

        String suffix = "@gmail.com";

        if (!s.endsWith(suffix)) {
            return false;
        }

        // at least 1 char before "@gmail.com"
        return s.length() > suffix.length();
    }

    // 6. Validate amount
    public static boolean isPositive(double amount) {
        return amount > 0;
    }
}
