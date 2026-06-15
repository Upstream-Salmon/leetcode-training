/*
 * @lc app=leetcode id=329 lang=java
 *
 * [329] Longest Increasing Path in a Matrix
 */

// @lc code=start
class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int lip = 1;
        int[][] memo = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                lip = Math.max(lip, dfs(matrix, r, c, memo));
            }
        }
        return lip;
    }

    private int dfs(int[][] matrix, int r, int c, int[][] memo) {
        int m = matrix.length, n = matrix[0].length;
        if (r < 0 || r >= m || c < 0 || c >= n)
            return 0;
        if (memo[r][c] != 0)
            return memo[r][c];
        int maxLen = 0;
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0], nextC = c + DIR[1];
            if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n
                    && matrix[r][c] < matrix[nextR][nextC])
                maxLen = Math.max(maxLen, dfs(matrix, nextR, nextC, memo));
        }
        memo[r][c] = maxLen + 1;
        return memo[r][c];
    }
}
// @lc code=end

