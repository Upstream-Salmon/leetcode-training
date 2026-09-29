/*
 * @lc app=leetcode id=36 lang=java
 *
 * [36] Valid Sudoku
 */

// @lc code=start
class Solution {
    public boolean isValidSudoku(char[][] board) {
        if (board == null || board.length != 9 || board[0].length != 9) {
            return false;
        }
        boolean[][] rowFilled = new boolean[9][9];
        boolean[][] colFilled = new boolean[9][9];
        boolean[][] boxFilled = new boolean[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int digit = board[r][c] - '1';
                    int boxIdx = (r / 3) * 3 + (c / 3);
                    if (rowFilled[r][digit] || colFilled[c][digit] || boxFilled[boxIdx][digit]) {
                        return false;
                    }
                    rowFilled[r][digit] = true;
                    colFilled[c][digit] = true;
                    boxFilled[boxIdx][digit] = true;
                }
            }
        }
        return true;
    }
}
// @lc code=end

