/*
 * @lc app=leetcode id=1584 lang=java
 *
 * [1584] Min Cost to Connect All Points
 */

// @lc code=start

import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(arr -> arr[1]));
        boolean[] visited = new boolean[points.length];
        pq.offer(new int[] {0, 0});
        int totalCost = 0, count = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            if (visited[curr[0]])
                continue;
            visited[curr[0]] = true;
            totalCost += curr[1];
            count++;
            if (count == points.length)
                break;
            int u = curr[0];
            for (int v = 0; v < points.length; v++) {
                if (!visited[v]) {
                    int distance = Math.abs(points[u][0] - points[v][0])
                            + Math.abs(points[u][1] - points[v][1]);
                    pq.add(new int[] {v, distance});
                }
            }
        }
        return totalCost;
    }
}
// @lc code=end

