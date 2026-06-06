/*
 * @lc app=leetcode id=778 lang=java
 *
 * [778] Swim in Rising Water
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    private int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[] {0, 0, grid[0][0]});
        visited[0][0] = true;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currR = curr[0];
            int currC = curr[1];
            int currTime = curr[2];
            if (currR == n - 1 && currC == n - 1)
                return currTime;
            for (int[] dir : dirs) {
                int nextR = currR + dir[0];
                int nextC = currC + dir[1];
                if (nextR >= 0 && nextR < n && nextC >= 0 && nextC < n && !visited[nextR][nextC]) {
                    int nextTime = Math.max(currTime, grid[nextR][nextC]);
                    pq.offer(new int[] {nextR, nextC, nextTime});
                    visited[nextR][nextC] = true;
                }
            }
        }
        return -1;
    }
}
// @lc code=end

