import java.util.*;

class Solution {

    private Map<String, Boolean> memo = new HashMap<>();

    public boolean isScramble(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        return solve(s1, s2);
    }

    private boolean solve(String s1, String s2) {

        // Same strings hain toh definitely scramble hain
        if (s1.equals(s2)) {
            return true;
        }

        // Already calculated result check karo
        String key = s1 + "#" + s2;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Character frequency check
        int[] freq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                memo.put(key, false);
                return false;
            }
        }

        int n = s1.length();

        // Har possible splitting position check karo
        for (int i = 1; i < n; i++) {

            // Case 1: Without swapping
            boolean withoutSwap =
                solve(s1.substring(0, i), s2.substring(0, i)) &&
                solve(s1.substring(i), s2.substring(i));

            if (withoutSwap) {
                memo.put(key, true);
                return true;
            }

            // Case 2: With swapping
            boolean withSwap =
                solve(s1.substring(0, i), s2.substring(n - i)) &&
                solve(s1.substring(i), s2.substring(0, n - i));

            if (withSwap) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }
}