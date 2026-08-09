/*
 * @lc app=leetcode id=64 lang=java
 *
 * [64] Minimum Path Sum
 */

// @lc code=start
class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] prev = new int[n];
        prev[0] = grid[0][0];
        for (int c = 1; c < n; c++) {
            prev[c] = prev[c - 1] + grid[0][c];
        }
        for (int r = 1; r < m; r++) {
            prev[0] += grid[r][0];
            for (int c = 1; c < n; c++) {
                prev[c] = Math.min(prev[c - 1], prev[c]) + grid[r][c];
            }
        }
        return prev[n - 1];
    }
}
// @lc code=end

