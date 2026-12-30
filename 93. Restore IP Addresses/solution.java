import java.util.*;

class Solution {

    public List<String> restoreIpAddresses(String s) {

        List<String> result = new ArrayList<>();
        List<String> parts = new ArrayList<>();

        backtrack(s, 0, parts, result);

        return result;
    }

    private void backtrack(
        String s,
        int index,
        List<String> parts,
        List<String> result
    ) {

        if (parts.size() == 4) {

            if (index == s.length()) {
                result.add(String.join(".", parts));
            }

            return;
        }

        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String segment = s.substring(index, index + len);

            // Leading zero check
            if (segment.length() > 1 && segment.charAt(0) == '0') {
                break;
            }

            int value = Integer.parseInt(segment);

            // IP segment must be between 0 and 255
            if (value > 255) {
                break;
            }

            parts.add(segment);

            backtrack(s, index + len, parts, result);

            // Backtracking
            parts.remove(parts.size() - 1);
        }
    }
}