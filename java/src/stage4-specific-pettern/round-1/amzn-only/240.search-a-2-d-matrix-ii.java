/*
 * @lc app=leetcode id=240 lang=java
 *
 * [240] Search a 2D Matrix II
 */

// @lc code=start
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int m = matrix.length, n = matrix[0].length;
        int r = 0, c = n - 1;
        while (r < m && c >= 0) {
            int curr = matrix[r][c];
            if (curr == target) {
                return true;
            } else if (curr > target) {
                c--;
            } else {
                r++;
            }
        }
        return false;
    }
}
// @lc code=end

