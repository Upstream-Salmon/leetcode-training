/*
 * @lc app=leetcode id=79 lang=java
 *
 * [79] Word Search
 */

// @lc code=start
class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (backtrack(board, r, c, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean backtrack(char[][] board, int r, int c, String word, int index) {
        if (index == word.length()) {
            return true;
        }
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                || board[r][c] != word.charAt(index)) {
            return false;
        }
        char ch = board[r][c];
        board[r][c] = '#';
        boolean found = backtrack(board, r + 1, c, word, index + 1)
                || backtrack(board, r - 1, c, word, index + 1)
                || backtrack(board, r, c + 1, word, index + 1)
                || backtrack(board, r, c - 1, word, index + 1);
        board[r][c] = ch;
        return found;
    }
}
// @lc code=end

