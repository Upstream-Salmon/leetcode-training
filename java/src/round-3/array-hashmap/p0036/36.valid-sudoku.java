/*
 * @lc app=leetcode id=36 lang=java
 *
 * [36] Valid Sudoku
 */

// @lc code=start
class Solution {
    private static final int BOX_SIZE = 9;
    private static final int SUB_BOX_SIZE = 3;

    public boolean isValidSudoku(char[][] board) {
        if (board == null || board.length != BOX_SIZE || board[0].length != BOX_SIZE)
            return false;
        boolean[][] raw = new boolean[BOX_SIZE][BOX_SIZE];
        boolean[][] col = new boolean[BOX_SIZE][BOX_SIZE];
        boolean[][] boxes = new boolean[BOX_SIZE][BOX_SIZE];

        for (int i = 0; i < BOX_SIZE; i++) {
            for (int j = 0; j < BOX_SIZE; j++) {
                if (board[i][j] == '.')
                    continue;
                int curr = board[i][j] - '1';
                int boxIdx = (i / SUB_BOX_SIZE) * SUB_BOX_SIZE + j / SUB_BOX_SIZE;
                if (raw[i][curr] == true || col[j][curr] == true || boxes[boxIdx][curr] == true)
                    return false;
                raw[i][curr] = true;
                col[j][curr] = true;
                boxes[boxIdx][curr] = true;
            }
        }
        return true;
    }
}
// @lc code=end

