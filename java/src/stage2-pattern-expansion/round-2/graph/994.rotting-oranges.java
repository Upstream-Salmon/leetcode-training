/*
 * @lc app=leetcode id=994 lang=java
 *
 * [994] Rotting Oranges
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0)
            return 0;
        int m = grid.length, n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int freshCount = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 2) {
                    queue.add(new int[] {r, c});
                } else if (grid[r][c] == 1) {
                    freshCount++;
                }
            }
        }
        return bfs(grid, queue, freshCount);
    }

    private int bfs(int[][] grid, Queue<int[]> queue, int freshCount) {
        int count = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean infected = false;
            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                int currR = curr[0];
                int currC = curr[1];
                for (int[] dir : dirs) {
                    int nextR = currR + dir[0];
                    int nextC = currC + dir[1];
                    if (nextR >= 0 && nextR < grid.length && nextC >= 0 && nextC < grid[0].length
                            && grid[nextR][nextC] == 1) {
                        queue.offer(new int[] {nextR, nextC});
                        grid[nextR][nextC] = 2;
                        infected = true;
                        freshCount--;
                    }
                }
            }
            if (infected)
                count++;
        }
        return freshCount == 0 ? count : -1;
    }
}
// @lc code=end

