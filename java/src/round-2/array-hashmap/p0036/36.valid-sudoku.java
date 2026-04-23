/*
 * @lc app=leetcode id=36 lang=java
 *
 * [36] Valid Sudoku
 */

// @lc code=start

class Solution {
    private static final int BOARD_SIZE = 9;

    public boolean isValidSudoku(char[][] board) {
        if (board == null || board.length != BOARD_SIZE || board[0].length != BOARD_SIZE)
            return false;
        boolean[][] rows = new boolean[BOARD_SIZE][BOARD_SIZE];
        boolean[][] cols = new boolean[BOARD_SIZE][BOARD_SIZE];
        boolean[][] boxes = new boolean[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == '.')
                    continue;
                int val = board[i][j] - '1';
                int boxIdx = (i / 3) * 3 + (j / 3);
                if (rows[i][val] == true || cols[j][val] == true || boxes[boxIdx][val] == true)
                    return false;

                rows[i][val] = true;
                cols[j][val] = true;
                boxes[boxIdx][val] = true;
            }
        }
        return true;
    }
}
// @lc code=end
