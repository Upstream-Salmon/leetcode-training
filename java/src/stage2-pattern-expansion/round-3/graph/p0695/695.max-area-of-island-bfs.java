/*
 * @lc app=leetcode id=695 lang=java
 *
 * [695] Max Area of Island
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0)
            return 0;
        int m = grid.length, n = grid[0].length;
        int maxCount = 0;
        Queue<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1)
                    maxCount = Math.max(maxCount, bfs(grid, r, c, q));
            }
        }
        return maxCount;
    }

    private int bfs(int[][] grid, int r, int c, Queue<int[]> q) {
        int m = grid.length, n = grid[0].length, count = 1;
        q.offer(new int[] {r, c});
        grid[r][c] = 0;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int currR = curr[0];
            int currC = curr[1];
            for (int[] DIR : DIRS) {
                int nextR = currR + DIR[0];
                int nextC = currC + DIR[1];
                if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n && grid[nextR][nextC] == 1) {
                    q.offer(new int[] {nextR, nextC});
                    grid[nextR][nextC] = 0;
                    count++;
                }
            }
        }
        return count;
    }
}
// @lc code=end

