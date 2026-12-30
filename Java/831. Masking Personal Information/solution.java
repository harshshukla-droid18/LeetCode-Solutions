
class Solution {
    public String maskPII(String s) {

        // Case 1: Email
        if (s.contains("@")) {

            s = s.toLowerCase();

            int atIndex = s.indexOf('@');

            String first = s.substring(0, 1);
            String last = s.substring(atIndex - 1, atIndex);

            String domain = s.substring(atIndex);

            return first + "*****" + last + domain;
        }

        // Case 2: Phone Number
        StringBuilder digits = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                digits.append(ch);
            }
        }

        int countryCodeLength = digits.length() - 10;

        String lastFour = digits.substring(digits.length() - 4);

        String localMask = "***-***-" + lastFour;

        if (countryCodeLength == 0) {
            return localMask;
        }

        StringBuilder result = new StringBuilder("+");

        for (int i = 0; i < countryCodeLength; i++) {
            result.append('*');
        }

        result.append('-').append(localMask);

        return result.toString();
    }
}
