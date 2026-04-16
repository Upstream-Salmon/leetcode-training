package binary_search.p0074_search_a_2d_matrix;

public class SolutionInit {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int total = m * n;
        int left = 0;
        int right = total - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int row = mid % n;
            int col = mid / n;
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}
