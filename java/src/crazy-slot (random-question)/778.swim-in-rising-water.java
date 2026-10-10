/*
 * @lc app=leetcode id=778 lang=java
 *
 * [778] Swim in Rising Water
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    private static final int[][] DIRS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public int swimInWater(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[] {0, 0, grid[0][0]});
        boolean[][] visited = new boolean[m][n];
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currX = curr[0], currY = curr[1], currCost = curr[2];
            if (visited[currX][currY]) {
                continue;
            }
            visited[currX][currY] = true;
            if (currX == m - 1 && currY == n - 1) {
                return currCost;
            }
            for (int[] DIR : DIRS) {
                int nextX = currX + DIR[0], nextY = currY + DIR[1];
                if (nextX >= 0 && nextX < m && nextY >= 0 && nextY < n) {
                    pq.offer(new int[] {nextX, nextY, Math.max(currCost, grid[nextX][nextY])});
                }
            }
        }
        return -1;
    }
}
// @lc code=end

