/*
 * @lc app=leetcode id=51 lang=java
 *
 * [51] N-Queens
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        boolean[] isColFilled = new boolean[n];
        boolean[] isDig1Filled = new boolean[2 * n];
        boolean[] isDig2Filled = new boolean[2 * n];
        backtracking(board, 0, isColFilled, isDig1Filled, isDig2Filled, res);
        return res;
    }

    private void backtracking(char[][] board, int row, boolean[] isColFilled,
            boolean[] isDig1Filled, boolean[] isDig2Filled, List<List<String>> res) {
        if (row == board.length) {
            res.add(construct(board));
            return;
        }
        for (int col = 0; col < board[0].length; col++) {
            int dig1Idx = row - col + board.length;
            int dig2Idx = row + col;
            if (!isColFilled[col] && !isDig1Filled[dig1Idx] && !isDig2Filled[dig2Idx]) {
                board[row][col] = 'Q';
                isColFilled[col] = true;
                isDig1Filled[dig1Idx] = true;
                isDig2Filled[dig2Idx] = true;
                backtracking(board, row + 1, isColFilled, isDig1Filled, isDig2Filled, res);
                board[row][col] = '.';
                isColFilled[col] = false;
                isDig1Filled[dig1Idx] = false;
                isDig2Filled[dig2Idx] = false;
            }
        }
    }

    private List<String> construct(char[][] board) {
        List<String> res = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < board[0].length; c++) {
                sb.append(board[r][c]);
            }
            res.add(sb.toString());
        }
        return res;
    };
}
// @lc code=end

