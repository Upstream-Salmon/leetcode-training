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

        int[] rows = new int[BOARD_SIZE];
        int[] cols = new int[BOARD_SIZE];
        int[] boxes = new int[BOARD_SIZE];

        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == '.')
                    continue;

                int val = board[i][j] - '1';
                int boxIdx = (i / 3) * 3 + j / 3;

                int mask = 1 << val;
                if ((rows[i] & mask) != 0 || (cols[j] & mask) != 0 || (boxes[boxIdx] & mask) != 0)
                    return false;
                rows[i] |= mask;
                cols[j] |= mask;
                boxes[boxIdx] |= mask;
            }
        }
        return true;

    }
}
// @lc code=end

