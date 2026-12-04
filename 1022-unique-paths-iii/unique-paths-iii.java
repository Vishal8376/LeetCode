class Solution {
    public int pathCounts(int[][] grid, int row, int col, boolean[][] visited, int remain) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length 
            || grid[row][col] == -1 || visited[row][col]) {
            return 0;
        }

        if (grid[row][col] == 2) {
            return (remain == 0) ? 1 : 0;
        }

        visited[row][col] = true;

        int up = pathCounts(grid, row - 1, col, visited, remain - 1);
        int down = pathCounts(grid, row + 1, col, visited, remain - 1);
        int left = pathCounts(grid, row, col - 1, visited, remain - 1);
        int right = pathCounts(grid, row, col + 1, visited, remain - 1);

        visited[row][col] = false;

        return up + down + left + right;
    }

    public int uniquePathsIII(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int startRow = 0, startCol = 0, remain = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    startRow = i;
                    startCol = j;
                    remain++;
                } else if (grid[i][j] == 0) {
                    remain++;
                }
            }
        }

        return pathCounts(grid, startRow, startCol, new boolean[m][n], remain);
    }
}
