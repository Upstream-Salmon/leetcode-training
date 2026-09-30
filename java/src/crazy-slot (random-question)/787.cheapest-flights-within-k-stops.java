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
        for (int[] fli : flights) {
            int u = fli[0], v = fli[1], cost = fli[2];
            adj.get(u).add(new int[] {v, cost});
        }
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {src, 0});
        int[] minPrice = new int[n];
        Arrays.fill(minPrice, Integer.MAX_VALUE);
        minPrice[src] = 0;
        while (!q.isEmpty() && k >= 0) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] arr = q.poll();
                int node = arr[0], currCost = arr[1];
                for (int[] nextArr : adj.get(node)) {
                    int next = nextArr[0], nextCost = nextArr[1];
                    int nextTotalCost = currCost + nextCost;
                    if (minPrice[next] > nextTotalCost) {
                        minPrice[next] = nextTotalCost;
                        q.offer(new int[] {next, nextTotalCost});
                    }
                }
            }
            k--;
        }
        return minPrice[dst] == Integer.MAX_VALUE ? -1 : minPrice[dst];
    }
}
// @lc code=end

