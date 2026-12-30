import java.util.*;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> current = new ArrayList<>();

        backtrack(s, 0, current, result);

        return result;
    }

    private void backtrack(String s, int start,
                           List<String> current,
                           List<List<String>> result) {

        // Entire string partition ho gayi
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Har possible substring check karo
        for (int end = start; end < s.length(); end++) {

            String substring = s.substring(start, end + 1);

            // Sirf palindrome substring select karo
            if (isPalindrome(substring)) {

                current.add(substring);

                // Remaining string ke liye recursion
                backtrack(s, end + 1, current, result);

                // Backtracking
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}