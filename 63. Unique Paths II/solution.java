class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int[] dp = new int[n];

        // Starting position
        dp[0] = 1;

        for (int row = 0; row < m; row++) {

            for (int col = 0; col < n; col++) {

                // Obstacle found
                if (obstacleGrid[row][col] == 1) {
                    dp[col] = 0;
                }

                // Add paths from the left
                else if (col > 0) {
                    dp[col] += dp[col - 1];
                }
            }
        }

        return dp[n - 1];
    }
}