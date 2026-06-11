/*
 * @lc app=leetcode id=329 lang=java
 *
 * [329] Longest Increasing Path in a Matrix
 */

// @lc code=start
class Solution {
    private static final int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] memo = new int[m][n];
        int lip = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                lip = Math.max(lip, dfs(matrix, r, c, memo));
            }
        }
        return lip;
    }

    private int dfs(int[][] matrix, int r, int c, int[][] memo) {
        if (r < 0 || r >= matrix.length || c < 0 || c >= matrix[0].length)
            return 0;
        if (memo[r][c] != 0)
            return memo[r][c];
        int longPath = 0;
        for (int[] dir : dirs) {
            int nextR = r + dir[0];
            int nextC = c + dir[1];
            if (nextR >= 0 && nextR < matrix.length && nextC >= 0 && nextC < matrix[0].length
                    && matrix[r][c] < matrix[nextR][nextC])
                longPath = Math.max(longPath, dfs(matrix, nextR, nextC, memo));
        }
        memo[r][c] = longPath + 1;
        return memo[r][c];
    }
}
// @lc code=end

