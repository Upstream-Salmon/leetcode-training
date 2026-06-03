/*
 * @lc app=leetcode id=130 lang=java
 *
 * [130] Surrounded Regions
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0)
            return;
        int m = board.length, n = board[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') {
                queue.offer(new int[] {r, 0});
                board[r][0] = '#';
            }
            if (board[r][n - 1] == 'O') {
                queue.offer(new int[] {r, n - 1});
                board[r][n - 1] = '#';
            }
        }
        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') {
                queue.offer(new int[] {0, c});
                board[0][c] = '#';
            }
            if (board[m - 1][c] == 'O') {
                queue.offer(new int[] {m - 1, c});
                board[m - 1][c] = '#';
            }
        }
        bfs(queue, board);
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == '#') {
                    board[r][c] = 'O';
                } else if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                }
            }
        }
    }

    private void bfs(Queue<int[]> queue, char[][] board) {
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int currR = curr[0];
            int currC = curr[1];
            for (int[] dir : dirs) {
                int nextR = currR + dir[0];
                int nextC = currC + dir[1];
                if (nextR >= 0 && nextR < board.length && nextC >= 0 && nextC < board[0].length
                        && board[nextR][nextC] == 'O') {
                    queue.offer(new int[] {nextR, nextC});
                    board[nextR][nextC] = '#';
                }
            }
        }
    }
}
// @lc code=end

