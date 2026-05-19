/*
 * @lc app=leetcode id=778 lang=java
 *
 * [778] Swim in Rising Water
 */

// @lc code=start

import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = grid[0][0];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[] {0, 0, grid[0][0]});

        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currX = curr[0], currY = curr[1], currMax = curr[2];

            if (currX == n - 1 && currY == n - 1)
                return currMax;

            if (dist[currX][currY] < curr[2])
                continue;
            for (int[] dir : dirs) {
                int nx = currX + dir[0];
                int ny = currY + dir[1];
                if (nx < 0 || nx >= n || ny < 0 || ny >= n)
                    continue;

                int nextMax = Math.max(currMax, grid[nx][ny]);
                if (nextMax < dist[nx][ny]) {
                    dist[nx][ny] = nextMax;
                    pq.offer(new int[] {nx, ny, nextMax});
                }

            }
        }
        return -1;
    }
}
// @lc code=end

// distは辿り着くまでに必要な最小水位
// pqには[x座標, y座標, そこに到達するまでのルート内の最高標高]を入れる。
