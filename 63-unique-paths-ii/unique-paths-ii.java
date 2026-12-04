class Solution {
    public int pathsCount(int[][] path , int row , int col , int[][] dp){
        if(row < 0 || row >= path.length || col < 0 || col >= path[0].length || path[row][col] != 0)
            return 0;
        
        if(row == path.length - 1 && col == path[0].length - 1)
            return 1;

        if(dp[row][col] != -1)
            return dp[row][col];
        
        return dp[row][col] = pathsCount(path , row + 1 , col , dp) + pathsCount(path , row , col + 1 , dp);
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[][] dp = new int[obstacleGrid.length + 1][obstacleGrid[0].length];
        for(int i = 0; i <= obstacleGrid.length ; i++)
            for(int j = 0; j < obstacleGrid[0].length ; j++)
                dp[i][j] = -1;
        return pathsCount(obstacleGrid , 0 , 0 , dp);
    }
}