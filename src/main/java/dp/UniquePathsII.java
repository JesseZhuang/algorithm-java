package dp;

/**
 * LeetCode 63, medium, Unique Paths II.
 */
public final class UniquePathsII {
    private UniquePathsII() {
    }

    // 1D rolling DP, time O(m*n), space O(n)
    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = 1;
        for (int[] row : obstacleGrid) { // outer O(m)
            for (int j = 0; j < n; j++) { // inner O(n), together O(m*n)
                if (row[j] == 1) {
                    dp[j] = 0;
                } else if (j > 0) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[n - 1];
    }

    // 2D DP with padding, time O(m*n), space O(m*n)
    public static int uniquePathsWithObstacles2D(int[][] obstacleGrid) {
        int m = obstacleGrid.length, n = obstacleGrid[0].length;
        int[][] dp = new int[m + 1][n + 1];
        dp[0][1] = 1;
        for (int i = 1; i <= m; i++) { // outer O(m)
            for (int j = 1; j <= n; j++) { // inner O(n), together O(m*n)
                if (obstacleGrid[i - 1][j - 1] == 0) {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        return dp[m][n];
    }
}
