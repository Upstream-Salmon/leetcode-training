/*
 * @lc app=leetcode id=79 lang=java
 *
 * [79] Word Search
 */

// @lc code=start
class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (dfs(board, r, c, 0, word)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, int r, int c, int i, String word) {
        int m = board.length, n = board[0].length;
        if (i == word.length()) {
            return true;
        }
        if (r < 0 || r >= m || c < 0 || c >= n || board[r][c] == '#') {
            return false;
        }
        if (word.charAt(i) != board[r][c]) {
            return false;
        }
        char ch = board[r][c];
        board[r][c] = '#';
        boolean result = false;
        for (int[] DIR : DIRS) {
            if (result) {
                break;
            }
            int nextR = r + DIR[0];
            int nextC = c + DIR[1];
            result = dfs(board, nextR, nextC, i + 1, word);
        }
        board[r][c] = ch;
        return result;
    }
}
// @lc code=end

