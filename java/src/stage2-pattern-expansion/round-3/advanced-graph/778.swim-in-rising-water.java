/*
 * @lc app=leetcode id=778 lang=java
 *
 * [778] Swim in Rising Water
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    private static int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[] {0, 0, grid[0][0]});
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currR = curr[0], currC = curr[1], currCost = curr[2];
            if (visited[currR][currC])
                continue;
            if (currR == n - 1 && currC == n - 1)
                return currCost;
            visited[currR][currC] = true;
            for (int[] DIR : DIRS) {
                int nextR = currR + DIR[0];
                int nextC = currC + DIR[1];
                if (nextR >= 0 && nextR < n && nextC >= 0 && nextC < n) {
                    pq.offer(new int[] {nextR, nextC, Math.max(currCost, grid[nextR][nextC])});
                }
            }
        }
        return -1;
    }
}
// @lc code=end

// pqの中身：r,c,grid[r][c]に到達するためのコスト
