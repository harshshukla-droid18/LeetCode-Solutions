
import java.util.*;

class Solution {

    private static final String[] keypad = {
        "", "", "abc", "def",
        "ghi", "jkl", "mno",
        "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits == null || digits.length() == 0) {
            return result;
        }

        StringBuilder current = new StringBuilder();

        backtrack(digits, 0, current, result);

        return result;
    }

    private void backtrack(
        String digits,
        int index,
        StringBuilder current,
        List<String> result
    ) {

        // All digits processed
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // Get letters for current digit
        String letters = keypad[digits.charAt(index) - '0'];

        for (int i = 0; i < letters.length(); i++) {

            // Choose a character
            current.append(letters.charAt(i));

            // Explore next digit
            backtrack(digits, index + 1, current, result);

            // Backtrack: remove last character
            current.deleteCharAt(current.length() - 1);
        }
    }
}
