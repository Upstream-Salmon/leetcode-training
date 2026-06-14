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
        boolean[] visited = new boolean[n];
        pq.offer(new int[] {0, 0});
        int totalCost = 0;
        int edgeConnecteed = 0;
        while (!pq.isEmpty() && edgeConnecteed < n) {
            int[] curr = pq.poll();
            int currIdx = curr[0], currCost = curr[1];
            if (visited[currIdx])
                continue;
            totalCost += currCost;
            visited[currIdx] = true;
            edgeConnecteed++;
            for (int i = 0; i < n; i++) {
                if (currIdx == i)
                    continue;
                if (visited[i])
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

// pqの中身：次のインデックス、コスト
