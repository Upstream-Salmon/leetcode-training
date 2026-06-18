/*
 * @lc app=leetcode id=787 lang=java
 *
 * [787] Cheapest Flights Within K Stops
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] flight : flights) {
            int u = flight[0], v = flight[1], cost = flight[2];
            adj.get(u).add(new int[] {v, cost});
        }
        int[] cost = new int[n];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[src] = 0;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {src, 0});
        int stops = 0, minCostInDist = Integer.MAX_VALUE;
        while (!q.isEmpty() && stops < k + 2) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int currIdx = curr[0], currTotalCost = curr[1];
                if (currIdx == dst) {
                    minCostInDist = Math.min(minCostInDist, currTotalCost);
                }
                for (int[] next : adj.get(currIdx)) {
                    int nextIdx = next[0], nextCost = next[1];
                    if (cost[nextIdx] > currTotalCost + nextCost) {
                        q.offer(new int[] {nextIdx, currTotalCost + nextCost});
                        cost[nextIdx] = currTotalCost + nextCost;
                    }
                }
            }
            stops++;
        }
        return minCostInDist != Integer.MAX_VALUE ? minCostInDist : -1;
    }
}
// @lc code=end

// 隣接リストの中身：ノード、コスト
// qの中身：点、総コスト
