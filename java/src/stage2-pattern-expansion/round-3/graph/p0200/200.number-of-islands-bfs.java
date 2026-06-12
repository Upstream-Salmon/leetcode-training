/*
 * @lc app=leetcode id=200 lang=java
 *
 * [200] Number of Islands
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0)
            return 0;
        int m = grid.length, n = grid[0].length;
        int count = 0;
        Queue<Integer> q = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == '1') {
                    bfs(grid, r, c, q);
                    count++;
                }
            }
        }
        return count;
    }

    private void bfs(char[][] grid, int r, int c, Queue<Integer> q) {
        int m = grid.length, n = grid[0].length;
        q.offer(r * n + c);
        grid[r][c] = '0';
        while (!q.isEmpty()) {
            int curr = q.poll();
            int currR = curr / n;
            int currC = curr % n;
            for (int[] DIR : DIRS) {
                int nextR = currR + DIR[0];
                int nextC = currC + DIR[1];
                if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n
                        && grid[nextR][nextC] == '1') {
                    q.offer(nextR * n + nextC);
                    grid[nextR][nextC] = '0';
                }
            }
        }
    }
}
// @lc code=end

