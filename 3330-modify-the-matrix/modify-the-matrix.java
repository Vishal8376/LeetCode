class Solution {
    public int[][] modifiedMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int col = 0; col < cols; col++) {
            int max = -1;
            for (int row = 0; row < rows; row++) {
                max = Math.max(max, matrix[row][col]);
            }
            for (int row = 0; row < rows; row++) {
                if (matrix[row][col] == -1) {
                    matrix[row][col] = max;
                }
            }
        }

        return matrix;
    }
}
