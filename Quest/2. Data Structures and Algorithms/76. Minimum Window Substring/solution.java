
class Solution {
    public String minWindow(String s, String t) {

        int[] freq = new int[128];

        // Store required character frequencies
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i)]++;
        }

        int left = 0;
        int required = t.length();

        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        // Expand window using right pointer
        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (freq[ch] > 0) {
                required--;
            }

            freq[ch]--;

            // Current window contains all required characters
            while (required == 0) {

                int windowLength = right - left + 1;

                // Update minimum window
                if (windowLength < minLength) {
                    minLength = windowLength;
                    startIndex = left;
                }

                // Remove left character from window
                char leftChar = s.charAt(left);

                freq[leftChar]++;

                if (freq[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(startIndex, startIndex + minLength);
    }
}
