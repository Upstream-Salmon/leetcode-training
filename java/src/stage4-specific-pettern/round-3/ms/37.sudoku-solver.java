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
        boolean[][] rowFilled = new boolean[9][9];
        boolean[][] colFilled = new boolean[9][9];
        boolean[][] boxFilled = new boolean[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.')
                    continue;
                int digit = board[i][j] - '1';
                rowFilled[i][digit] = true;
                colFilled[j][digit] = true;
                int boxIdx = (i / 3) * 3 + j / 3;
                boxFilled[boxIdx][digit] = true;
            }
        }
        backtrack(board, 0, 0, rowFilled, colFilled, boxFilled);
    }

    private boolean backtrack(char[][] board, int row, int col, boolean[][] rowFilled,
            boolean[][] colFilled, boolean[][] boxFilled) {
        if (row == 9) {
            return true;
        }
        if (col == 9) {
            return backtrack(board, row + 1, 0, rowFilled, colFilled, boxFilled);
        }
        if (board[row][col] != '.') {
            return backtrack(board, row, col + 1, rowFilled, colFilled, boxFilled);
        }
        for (char c = '1'; c <= '9'; c++) {
            int cVal = c - '1';
            int boxIdx = (row / 3) * 3 + col / 3;
            if (!rowFilled[row][cVal] && !colFilled[col][cVal] && !boxFilled[boxIdx][cVal]) {
                rowFilled[row][cVal] = true;
                colFilled[col][cVal] = true;
                boxFilled[boxIdx][cVal] = true;
                board[row][col] = c;
                if (backtrack(board, row, col + 1, rowFilled, colFilled, boxFilled)) {
                    return true;
                }
                rowFilled[row][cVal] = false;
                colFilled[col][cVal] = false;
                boxFilled[boxIdx][cVal] = false;
                board[row][col] = '.';
            }
        }
        return false;
    }
}
// @lc code=end

