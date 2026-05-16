/*
 * @lc app=leetcode id=130 lang=java
 *
 * [130] Surrounded Regions
 */

// @lc code=start
class Solution {
    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0)
            return;
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; i++) {
            dfs(board, i, 0);
        }
        for (int j = 1; j < n; j++) {
            dfs(board, 0, j);
        }
        for (int i = 1; i < m; i++) {
            dfs(board, i, n - 1);
        }
        for (int j = 1; j < n - 1; j++) {
            dfs(board, m - 1, j);
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = board[i][j] == 'T' ? 'O' : 'X';
            }
        }
    }

    private void dfs(char[][] board, int i, int j) {
        if (i < 0 || board.length <= i || j < 0 || board[0].length <= j)
            return;
        if (board[i][j] == 'T' || board[i][j] == 'X')
            return;
        board[i][j] = 'T';
        dfs(board, i - 1, j);
        dfs(board, i + 1, j);
        dfs(board, i, j - 1);
        dfs(board, i, j + 1);
    }
}
// @lc code=end

