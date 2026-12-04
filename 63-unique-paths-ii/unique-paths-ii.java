class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        if (obstacleGrid[0][0] != 0 || obstacleGrid[m - 1][n - 1] != 0) {
            return 0;
        }

        int[][] dp = new int[m][n];
        dp[m - 1][n - 1] = 1;

        for (int row = m - 1; row >= 0; row--) {
            for (int col = n - 1; col >= 0; col--) {
                if (row == m - 1 && col == n - 1) {
                    continue;
                }
                if (obstacleGrid[row][col] != 0) {
                    dp[row][col] = 0;
                    continue;
                }

                int down = (row + 1 < m) ? dp[row + 1][col] : 0;
                int right = (col + 1 < n) ? dp[row][col + 1] : 0;
                dp[row][col] = down + right;
            }
        }

        return dp[0][0];
    }
}