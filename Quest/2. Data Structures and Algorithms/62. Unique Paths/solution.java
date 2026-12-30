class Solution {
    public int uniquePaths(int m, int n) {

        int[] dp = new int[n];

        // First row: only one possible path
        for (int col = 0; col < n; col++) {
            dp[col] = 1;
        }

        // Calculate paths for remaining rows
        for (int row = 1; row < m; row++) {

            for (int col = 1; col < n; col++) {

                dp[col] = dp[col] + dp[col - 1];
            }
        }

        return dp[n - 1];
    }
}