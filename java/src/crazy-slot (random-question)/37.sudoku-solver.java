/*
 * @lc app=leetcode id=37 lang=java
 *
 * [37] Sudoku Solver
 */

// @lc code=start
class Solution {
    public void solveSudoku(char[][] board) {
        int m = board.length, n = board[0].length;
        boolean[][] rowFilled = new boolean[9][9];
        boolean[][] colFilled = new boolean[9][9];
        boolean[][] boxFilled = new boolean[9][9];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == '.') {
                    continue;
                }
                int idx = board[r][c] - '1';
                int boxIdx = (r / 3) * 3 + c / 3;
                rowFilled[r][idx] = true;
                colFilled[c][idx] = true;
                boxFilled[boxIdx][idx] = true;
            }
        }
        dfs(board, 0, 0, rowFilled, colFilled, boxFilled);
    }

    private boolean dfs(char[][] board, int r, int c, boolean[][] rowFilled, boolean[][] colFilled,
            boolean[][] boxFilled) {
        if (r > 8) {
            return true;
        }
        if (c > 8) {
            return dfs(board, r + 1, 0, rowFilled, colFilled, boxFilled);
        }
        if (board[r][c] != '.') {
            return dfs(board, r, c + 1, rowFilled, colFilled, boxFilled);
        }
        for (char character = '1'; character <= '9'; character++) {
            int cIdx = character - '1';
            int boxIdx = (r / 3) * 3 + c / 3;
            if (rowFilled[r][cIdx] || colFilled[c][cIdx] || boxFilled[boxIdx][cIdx]) {
                continue;
            }
            board[r][c] = character;
            rowFilled[r][cIdx] = true;
            colFilled[c][cIdx] = true;
            boxFilled[boxIdx][cIdx] = true;
            if (dfs(board, r, c + 1, rowFilled, colFilled, boxFilled)) {
                return true;
            }
            board[r][c] = '.';
            rowFilled[r][cIdx] = false;
            colFilled[c][cIdx] = false;
            boxFilled[boxIdx][cIdx] = false;
        }
        return false;
    }
}
// @lc code=end

