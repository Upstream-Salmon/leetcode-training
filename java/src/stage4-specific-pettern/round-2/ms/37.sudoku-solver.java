/*
 * @lc app=leetcode id=37 lang=java
 *
 * [37] Sudoku Solver
 */

// @lc code=start
class Solution {
    public void solveSudoku(char[][] board) {
        if (board == null || board.length != 9 || board[0].length != 9) {
            return;
        }
        boolean[][] isRowFilled = new boolean[9][9];
        boolean[][] isColFilled = new boolean[9][9];
        boolean[][] isBoxFilled = new boolean[9][9];
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board.length; c++) {
                if (board[r][c] == '.')
                    continue;
                int num = board[r][c] - '1';
                int boxIdx = (r / 3) * 3 + c / 3;
                isRowFilled[r][num] = true;
                isColFilled[c][num] = true;
                isBoxFilled[boxIdx][num] = true;
            }
        }
        backtrack(board, 0, 0, isRowFilled, isColFilled, isBoxFilled);
    }

    private boolean backtrack(char[][] board, int row, int col, boolean[][] isRowFilled,
            boolean[][] isColFilled, boolean[][] isBoxFilled) {
        if (row == board.length) {
            return true;
        }
        if (col == board[0].length) {
            return backtrack(board, row + 1, 0, isRowFilled, isColFilled, isBoxFilled);
        }
        if (board[row][col] != '.') {
            return backtrack(board, row, col + 1, isRowFilled, isColFilled, isBoxFilled);
        }
        for (char c = '1'; c <= '9'; c++) {
            int num = c - '1';
            int boxIdx = (row / 3) * 3 + col / 3;
            if (isRowFilled[row][num] || isColFilled[col][num] || isBoxFilled[boxIdx][num]) {
                continue;
            }
            board[row][col] = c;
            isRowFilled[row][num] = true;
            isColFilled[col][num] = true;
            isBoxFilled[boxIdx][num] = true;
            if (backtrack(board, row, col + 1, isRowFilled, isColFilled, isBoxFilled)) {
                return true;
            }
            board[row][col] = '.';
            isRowFilled[row][num] = false;
            isColFilled[col][num] = false;
            isBoxFilled[boxIdx][num] = false;
        }
        return false;
    }
}
// @lc code=end

