/*
 * @lc app=leetcode id=329 lang=java
 *
 * [329] Longest Increasing Path in a Matrix
 */

// @lc code=start
class Solution {
    private static final int[][] DIRS = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0)
            return 0;
        int m = matrix.length, n = matrix[0].length;
        int[][] memo = new int[m][n];
        int maxPath = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                maxPath = Math.max(maxPath, dfs(matrix, i, j, memo));
            }
        }
        return maxPath;
    }

    private int dfs(int[][] matrix, int i, int j, int[][] memo) {
        if (memo[i][j] != 0)
            return memo[i][j];
        int max = 1;
        for (int[] d : DIRS) {
            int ni = i + d[0], nj = j + d[1];
            if (ni < 0 || ni >= matrix.length || nj < 0 || nj >= matrix[0].length)
                continue;
            if (matrix[ni][nj] > matrix[i][j]) {
                max = Math.max(max, 1 + dfs(matrix, ni, nj, memo));
            }
        }
        memo[i][j] = max;
        return max;
    }
}
// @lc code=end

