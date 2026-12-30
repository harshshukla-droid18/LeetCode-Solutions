class Solution {
    public String shortestPalindrome(String s) {
        int n = s.length();

        if (n <= 1) {
            return s;
        }

        String reversed = new StringBuilder(s).reverse().toString();

        String combined = s + "#" + reversed;

        int[] lps = new int[combined.length()];

        int i = 1;
        int len = 0;

        while (i < combined.length()) {

            if (combined.charAt(i) == combined.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len > 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        int palindromeLength = lps[combined.length() - 1];

        String toAdd = reversed.substring(0, n - palindromeLength);

        return toAdd + s;
    }
}