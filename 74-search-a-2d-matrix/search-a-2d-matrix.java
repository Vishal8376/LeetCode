class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rown = 0;
        int col = matrix[0].length - 1;
        int s = 0;
        int e = matrix.length - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (matrix[mid][0] <= target && target <= matrix[mid][col]) {
                rown = mid;
                break;
            } else if (matrix[mid][col] < target) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }

        int left = 0;
        int right = matrix[rown].length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (matrix[rown][mid] == target) {
                return true;
            } else if (matrix[rown][mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return false;
    }
}
