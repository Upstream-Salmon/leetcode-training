/*
 * @lc app=leetcode id=778 lang=java
 *
 * [778] Swim in Rising Water
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int swimInWater(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0)
            return 0;
        int m = grid.length, n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[] {0, 0, grid[0][0]});
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currR = curr[0], currC = curr[1], currCost = curr[2];
            if (visited[currR][currC]) {
                continue;
            }
            if (currR == m - 1 && currC == n - 1)
                return currCost;
            visited[currR][currC] = true;
            for (int[] DIR : DIRS) {
                int nextR = currR + DIR[0], nextC = currC + DIR[1];
                if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n && !visited[nextR][nextC]) {
                    pq.offer(new int[] {nextR, nextC, Math.max(currCost, grid[nextR][nextC])});
                }
            }
        }
        return -1;
    }
}
// @lc code=end

// pqの中身：r,c,cost;
