/*
 * @lc app=leetcode id=695 lang=java
 *
 * [695] Max Area of Island
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        int maxArea = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] != 0) {
                    grid[r][c] = 0;
                    q.offer(new int[] {r, c});
                    maxArea = Math.max(maxArea, bfs(grid, q));
                }
            }
        }
        return maxArea;
    }

    private int bfs(int[][] grid, Queue<int[]> q) {
        int m = grid.length, n = grid[0].length;
        int count = 1;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int currR = curr[0];
            int currC = curr[1];
            for (int[] DIR : DIRS) {
                int nextR = currR + DIR[0];
                int nextC = currC + DIR[1];
                if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n && grid[nextR][nextC] == 1) {
                    grid[nextR][nextC] = 0;
                    count++;
                    q.offer(new int[] {nextR, nextC});
                }
            }
        }
        return count;
    }
}
// @lc code=end

