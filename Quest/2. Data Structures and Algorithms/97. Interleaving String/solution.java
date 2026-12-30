class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {

        int m = s1.length();
        int n = s2.length();

        // Length mismatch means interleaving is impossible
        if (m + n != s3.length()) {
            return false;
        }

        boolean[] dp = new boolean[n + 1];

        // Base case: Both strings are empty
        dp[0] = true;

        // Initialize first row using s2
        for (int j = 1; j <= n; j++) {

            dp[j] = dp[j - 1] &&
                    s2.charAt(j - 1) == s3.charAt(j - 1);
        }

        // Process s1
        for (int i = 1; i <= m; i++) {

            // Initialize first column using s1
            dp[0] = dp[0] &&
                    s1.charAt(i - 1) == s3.charAt(i - 1);

            for (int j = 1; j <= n; j++) {

                char ch = s3.charAt(i + j - 1);

                boolean fromS1 =
                    dp[j] &&
                    s1.charAt(i - 1) == ch;

                boolean fromS2 =
                    dp[j - 1] &&
                    s2.charAt(j - 1) == ch;

                dp[j] = fromS1 || fromS2;
            }
        }

        return dp[n];
    }
}