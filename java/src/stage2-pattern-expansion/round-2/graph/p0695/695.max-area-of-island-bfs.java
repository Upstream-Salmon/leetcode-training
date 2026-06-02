/*
 * @lc app=leetcode id=695 lang=java
 *
 * [695] Max Area of Island
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int maxCount = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int currCount = bfs(grid, r, c);
                    maxCount = Math.max(maxCount, currCount);
                }
            }
        }
        return maxCount;
    }

    private int bfs(int[][] grid, int r, int c) {
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[] {r, c});
        grid[r][c] = 0;
        int count = 1;
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int currR = curr[0];
            int currC = curr[1];
            for (int[] dir : dirs) {
                int nextR = currR + dir[0];
                int nextC = currC + dir[1];
                if (nextR >= 0 && nextR < grid.length && nextC >= 0 && nextC < grid[0].length
                        && grid[nextR][nextC] == 1) {
                    queue.offer(new int[] {nextR, nextC});
                    grid[nextR][nextC] = 0;
                    count++;
                }
            }
        }
        return count;
    }
}
// @lc code=end

