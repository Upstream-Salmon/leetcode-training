/*
 * @lc app=leetcode id=787 lang=java
 *
 * [787] Cheapest Flights Within K Stops
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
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
        int[] price = new int[n];
        Arrays.fill(price, Integer.MAX_VALUE);
        price[src] = 0;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {src, 0});
        int stops = 0, minCostInDst = Integer.MAX_VALUE;
        while (!q.isEmpty() && stops < k + 2) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int currIdx = curr[0], currTotalCost = curr[1];
                if (currIdx == dst) {
                    minCostInDst = Math.min(minCostInDst, currTotalCost);
                }
                for (int[] next : adj.get(currIdx)) {
                    int nextIdx = next[0], nextCost = next[1];
                    if (price[nextIdx] > currTotalCost + nextCost) {
                        price[nextIdx] = currTotalCost + nextCost;
                        q.offer(new int[] {nextIdx, currTotalCost + nextCost});
                    }
                }
            }
            stops++;
        }
        return minCostInDst == Integer.MAX_VALUE ? -1 : minCostInDst;
    }
}
// @lc code=end

// qの中身：点、総コスト
