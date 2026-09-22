/*
 * @lc app=leetcode id=329 lang=java
 *
 * [329] Longest Increasing Path in a Matrix
 */

// @lc code=start
class Solution {
    private static final int[][] DIRS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] lipCash = new int[m][n];
        int lip = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                lip = Math.max(lip, dfs(matrix, r, c, lipCash));
            }
        }
        return lip;
    }

    private int dfs(int[][] matrix, int r, int c, int[][] lipCash) {
        int m = matrix.length, n = matrix[0].length;
        if (lipCash[r][c] != 0) {
            return lipCash[r][c];
        }
        int lip = 1;
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0], nextC = c + DIR[1];
            if (nextR < 0 || nextR >= m || nextC < 0 || nextC >= n
                    || matrix[r][c] >= matrix[nextR][nextC]) {
                continue;
            }
            lip = Math.max(lip, 1 + dfs(matrix, nextR, nextC, lipCash));
        }
        lipCash[r][c] = lip;
        return lip;
    }
}
// @lc code=end

