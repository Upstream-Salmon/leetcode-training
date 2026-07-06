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
        List<List<String>> result = new ArrayList<>();

        char[][] board = new char[n][n];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                board[r][c] = '.';
            }
        }

        boolean[] cols = new boolean[n];
        boolean[] dig1 = new boolean[2 * n];
        boolean[] dig2 = new boolean[2 * n];

        backtrack(0, n, board, cols, dig1, dig2, result);
        return result;
    }

    private void backtrack(int row, int n, char[][] board, boolean[] cols, boolean[] dig1,
            boolean[] dig2, List<List<String>> result) {
        if (row == n) {
            result.add(construct(board));
            return;
        }
        for (int col = 0; col < n; col++) {
            int dig1Idx = row - col + n;
            int dig2Idx = row + col;
            if (cols[col] || dig1[dig1Idx] || dig2[dig2Idx]) {
                continue;
            }
            board[row][col] = 'Q';
            cols[col] = true;
            dig1[dig1Idx] = true;
            dig2[dig2Idx] = true;
            backtrack(row + 1, n, board, cols, dig1, dig2, result);
            board[row][col] = '.';
            cols[col] = false;
            dig1[dig1Idx] = false;
            dig2[dig2Idx] = false;
        }
    }

    private List<String> construct(char[][] board) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            res.add(new String(board[i]));
        }
        return res;
    }
}
// @lc code=end

