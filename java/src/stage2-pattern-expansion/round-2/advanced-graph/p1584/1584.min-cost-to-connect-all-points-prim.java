/*
 * @lc app=leetcode id=1584 lang=java
 *
 * [1584] Min Cost to Connect All Points
 */

// @lc code=start

import java.util.PriorityQueue;
import java.util.Queue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        int n = points.length;
        boolean[] visited = new boolean[n];
        int totalCost = 0, connectedPoints = 0;
        minHeap.offer(new int[] {0, 0});
        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            if (visited[curr[0]])
                continue;
            visited[curr[0]] = true;
            totalCost += curr[1];
            connectedPoints++;
            if (connectedPoints == n)
                return totalCost;
            for (int i = 0; i < n; i++) {
                if (i == curr[0] || visited[i])
                    continue;
                int cost = Math.abs(points[curr[0]][0] - points[i][0])
                        + Math.abs(points[curr[0]][1] - points[i][1]);
                minHeap.offer(new int[] {i, cost});
            }
        }
        return 0;
    }
}
// @lc code=end

