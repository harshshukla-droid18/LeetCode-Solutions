import java.util.*;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {

        Set<String> dictionary = new HashSet<>(wordDict);

        int n = s.length();

        boolean[] dp = new boolean[n + 1];

        // Empty string can always be segmented
        dp[0] = true;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                // Previous substring must be valid
                if (dp[j]) {

                    String word = s.substring(j, i);

                    if (dictionary.contains(word)) {
                        dp[i] = true;
                        break;
                    }
                }
            }
        }

        return dp[n];
    }
}