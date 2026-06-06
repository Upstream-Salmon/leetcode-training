/*
 * @lc app=leetcode id=787 lang=java
 *
 * [787] Cheapest Flights Within K Stops
 */

// @lc code=start

import java.util.ArrayList;
import java.util.PriorityQueue;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        for (int[] flight : flights) {
            int u = flight[0];
            int v = flight[1];
            int cost = flight[2];
            adj.get(u).add(new int[] {v, cost});
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[] {src, 0, 0}); // ノード、累計コスト、停留所の数
        int[][] dist = new int[n][k + 2];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[src][0] = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currNode = curr[0], currTotalCost = curr[1], currStops = curr[2];
            if (currNode == dst)
                return currTotalCost;
            if (currStops > k)
                continue;
            for (int[] next : adj.get(currNode)) {
                int nextNode = next[0], nextCost = next[1],
                        nextTotalCost = currTotalCost + nextCost;
                int nextStops = currStops + 1;
                if (nextTotalCost < dist[nextNode][nextStops]) {
                    dist[nextNode][nextStops] = nextTotalCost;
                    pq.offer(new int[] {nextNode, nextTotalCost, nextStops});
                }
            }
        }
        return -1;
    }
}
// @lc code=end

