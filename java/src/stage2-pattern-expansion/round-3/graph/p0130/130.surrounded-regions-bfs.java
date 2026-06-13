/*
 * @lc app=leetcode id=130 lang=java
 *
 * [130] Surrounded Regions
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0)
            return;
        int m = board.length, n = board[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') {
                q.offer(new int[] {r, 0});
                board[r][0] = '#';
            }
            if (board[r][n - 1] == 'O') {
                q.offer(new int[] {r, n - 1});
                board[r][n - 1] = '#';
            }
        }
        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') {
                q.offer(new int[] {0, c});
                board[0][c] = '#';
            }
            if (board[m - 1][c] == 'O') {
                q.offer(new int[] {m - 1, c});
                board[m - 1][c] = '#';
            }
        }
        bfs(board, q);
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void bfs(char[][] board, Queue<int[]> q) {
        int m = board.length, n = board[0].length;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int currR = curr[0];
            int currC = curr[1];
            for (int[] DIR : DIRS) {
                int nextR = currR + DIR[0];
                int nextC = currC + DIR[1];
                if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n
                        && board[nextR][nextC] == 'O') {
                    q.offer(new int[] {nextR, nextC});
                    board[nextR][nextC] = '#';
                }
            }
        }
    }
}
// @lc code=end

