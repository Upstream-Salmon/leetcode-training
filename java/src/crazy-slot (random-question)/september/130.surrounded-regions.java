/*
 * @lc app=leetcode id=130 lang=java
 *
 * [130] Surrounded Regions
 */

// @lc code=start
class Solution {
    private static final int[][] DIRS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }
        int m = board.length, n = board[0].length;
        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') {
                dfs(board, r, 0);
            }
            if (board[r][n - 1] == 'O') {
                dfs(board, r, n - 1);
            }
        }
        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') {
                dfs(board, 0, c);
            }
            if (board[m - 1][c] == 'O') {
                dfs(board, m - 1, c);
            }
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == '#') {
                    board[r][c] = 'O';
                } else if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                }
            }
        }
    }

    private void dfs(char[][] board, int r, int c) {
        int m = board.length, n = board[0].length;
        if (r < 0 || r >= m || c < 0 || c >= n || board[r][c] != 'O') {
            return;
        }
        board[r][c] = '#';
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0], nextC = c + DIR[1];
            dfs(board, nextR, nextC);
        }
    }
}
// @lc code=end

