class Solution {
    public int rearrangeSticks(int n, int k) {

        int MOD = 1_000_000_007;

        int[] dp = new int[k + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = Math.min(i, k); j >= 1; j--) {

                dp[j] = (int) (
                    (dp[j - 1] + (long) (i - 1) * dp[j]) % MOD
                );
            }

            dp[0] = 0;
        }

        return dp[k];
    }
}