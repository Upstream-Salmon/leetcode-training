/*
 * @lc app=leetcode id=329 lang=java
 *
 * [329] Longest Increasing Path in a Matrix
 */

// @lc code=start
class Solution {
    private final int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length, maxPath = 0;
        int[][] memo = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int currPath = dfs(matrix, i, j, memo);
                maxPath = Math.max(maxPath, currPath);
            }
        }
        return maxPath;
    }

    private int dfs(int[][] matrix, int r, int c, int[][] memo) {
        if (memo[r][c] != 0)
            return memo[r][c];
        int maxLen = 1;
        for (int[] dir : dirs) {
            int nextR = r + dir[0], nextC = c + dir[1];
            if (nextR >= 0 && nextR < matrix.length && nextC >= 0 && nextC < matrix[0].length
                    && matrix[nextR][nextC] > matrix[r][c]) {
                int nextPath = dfs(matrix, nextR, nextC, memo) + 1;
                maxLen = Math.max(nextPath, maxLen);
            }
        }
        memo[r][c] = maxLen;
        return maxLen;
    }
}
// @lc code=end

// memo[i][j]の定義：matrix[i][j]からの最長増加パス数
