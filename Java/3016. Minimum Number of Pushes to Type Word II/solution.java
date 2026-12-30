class Solution {
    public int minimumPushes(String word) {
        int[] freq = new int[26];

        // Step 1: Count frequency of each character
        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        // Step 2: Sort frequencies in descending order
        java.util.Arrays.sort(freq);

        // Step 3: Calculate minimum pushes
        int totalPushes = 0;

        for (int i = 0; i < 26; i++) {
            int frequency = freq[25 - i];

            int pushCount = (i / 8) + 1;

            totalPushes += frequency * pushCount;
        }

        return totalPushes;
    }
}