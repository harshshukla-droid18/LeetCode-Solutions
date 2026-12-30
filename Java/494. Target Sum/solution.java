class Solution {
    public int findTargetSumWays(int[] nums, int target) {

        int totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        // Target cannot be achieved
        if (Math.abs(target) > totalSum) {
            return 0;
        }

        // Subset sum transformation
        if ((totalSum + target) % 2 != 0) {
            return 0;
        }

        int requiredSum = (totalSum + target) / 2;

        int[] dp = new int[requiredSum + 1];

        dp[0] = 1;

        for (int num : nums) {

            for (int j = requiredSum; j >= num; j--) {

                dp[j] += dp[j - num];
            }
        }

        return dp[requiredSum];
    }
}