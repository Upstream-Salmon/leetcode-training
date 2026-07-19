/*
 * @lc app=leetcode id=79 lang=java
 *
 * [79] Word Search
 */

// @lc code=start
class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (dfs(board, r, c, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, int r, int c, String word, int idx) {
        int m = board.length, n = board[0].length;
        if (idx == word.length()) {
            return true;
        }
        if (r < 0 || r >= m || c < 0 || c >= n || board[r][c] == '#') {
            return false;
        }
        if (word.charAt(idx) != board[r][c]) {
            return false;
        }
        char ch = board[r][c];
        board[r][c] = '#';
        boolean res = false;
        for (int[] DIR : DIRS) {
            int nextR = DIR[0] + r;
            int nextC = DIR[1] + c;
            res |= dfs(board, nextR, nextC, word, idx + 1);
            if (res == true) {
                break;
            }
        }
        board[r][c] = ch;
        return res;
    }
}
// @lc code=end

