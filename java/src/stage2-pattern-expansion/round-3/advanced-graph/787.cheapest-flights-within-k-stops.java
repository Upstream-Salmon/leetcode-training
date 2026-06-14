/*
 * @lc app=leetcode id=787 lang=java
 *
 * [787] Cheapest Flights Within K Stops
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] fli : flights) {
            int u = fli[0], v = fli[1], cost = fli[2];
            adj.get(u).add(new int[] {v, cost});
        }
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {src, 0});
        int stops = 0, minTotalCost = Integer.MAX_VALUE;
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        while (!q.isEmpty() && stops <= k + 1) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int currNode = curr[0], currTotalCost = curr[1];
                if (currNode == dst) {
                    minTotalCost = Math.min(minTotalCost, currTotalCost);
                    continue;
                }
                for (int[] next : adj.get(currNode)) {
                    int nextNode = next[0], nextCost = next[1];
                    if (dist[nextNode] > currTotalCost + nextCost) {
                        q.offer(new int[] {nextNode, currTotalCost + nextCost});
                        dist[nextNode] = currTotalCost + nextCost;
                    }
                }
            }
            stops++;
        }
        return minTotalCost != Integer.MAX_VALUE ? minTotalCost : -1;
    }
}
// @lc code=end

// adjの中身：点、そこへの区間コスト
// qの中身：点、そこまでのコスト
