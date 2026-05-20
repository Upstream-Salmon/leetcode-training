/*
 * @lc app=leetcode id=787 lang=java
 *
 * [787] Cheapest Flights Within K Stops
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] flight : flights) {
            graph.putIfAbsent(flight[0], new ArrayList<>());
            graph.get(flight[0]).add(new int[] {flight[1], flight[2]});
        }

        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] {src, 0});

        int stops = 0;
        while (!queue.isEmpty() && stops <= k) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                int u = curr[0];
                int cost = curr[1];

                if (!graph.containsKey(u))
                    continue;
                for (int[] neighbor : graph.get(u)) {
                    int v = neighbor[0];
                    int price = neighbor[1];
                    if (cost + price < prices[v]) {
                        prices[v] = cost + price;
                        queue.offer(new int[] {v, prices[v]});
                    }
                }
            }
            stops++;
        }
        return prices[dst] != Integer.MAX_VALUE ? prices[dst] : -1;
    }
}
// @lc code=end

// 隣接グラフの中身は出発地-> List<[目的地,コスト]>
// pricesはi番目に行くための最小コスト
// queueの中身は{現在地、そこに行くまでのコスト}
