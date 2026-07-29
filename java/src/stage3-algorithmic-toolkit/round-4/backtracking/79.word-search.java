/*
 * @lc app=leetcode id=79 lang=java
 *
 * [79] Word Search
 */

// @lc code=start
class Solution {
    private static int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return false;
        }
        int m = board.length, n = board[0].length;
        char[] chars = word.toCharArray();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (backtrack(board, r, c, 0, chars)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean backtrack(char[][] board, int r, int c, int i, char[] chars) {
        if (i == chars.length) {
            return true;
        }
        int m = board.length, n = board[0].length;
        if (r < 0 || r >= m || c < 0 || c >= n || board[r][c] == '#') {
            return false;
        }
        if (board[r][c] != chars[i]) {
            return false;
        }
        char ch = board[r][c];
        board[r][c] = '#';
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0], nextC = c + DIR[1];
            if (backtrack(board, nextR, nextC, i + 1, chars)) {
                return true;
            }
        }
        board[r][c] = ch;
        return false;
    }
}
// @lc code=end

