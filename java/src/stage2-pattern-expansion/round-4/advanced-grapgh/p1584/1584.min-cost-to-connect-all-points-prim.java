/*
 * @lc app=leetcode id=1584 lang=java
 *
 * [1584] Min Cost to Connect All Points
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[] {0, 0});
        boolean[] visited = new boolean[n];
        int connectedPoints = 0, totalCost = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currIdx = curr[0];
            if (visited[currIdx])
                continue;
            visited[currIdx] = true;
            connectedPoints++;
            totalCost += curr[1];
            if (connectedPoints == n)
                return totalCost;
            for (int i = 0; i < n; i++) {
                if (currIdx == i || visited[i])
                    continue;
                int cost = Math.abs(points[currIdx][0] - points[i][0])
                        + Math.abs(points[currIdx][1] - points[i][1]);
                pq.offer(new int[] {i, cost});
            }
        }
        return totalCost;
    }
}
// @lc code=end

// pqの中身：点のインデックス、コスト
