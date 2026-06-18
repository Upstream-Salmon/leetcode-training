/*
 * @lc app=leetcode id=743 lang=java
 *
 * [743] Network Delay Time
 */

// @lc code=start

import java.util.ArrayList;
import java.util.PriorityQueue;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++)
            adj.add(new ArrayList<>());
        for (int[] time : times) {
            int u = time[0], v = time[1], cost = time[2];
            adj.get(u).add(new int[] {v, cost});
        }
        boolean[] visited = new boolean[n + 1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[] {k, 0});
        int reachCount = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currIdx = curr[0], currTotalCost = curr[1];
            if (visited[currIdx])
                continue;
            visited[currIdx] = true;
            reachCount++;
            if (reachCount == n)
                return currTotalCost;
            for (int[] next : adj.get(currIdx)) {
                int nextIdx = next[0], nextCost = next[1];
                if (!visited[nextIdx]) {
                    pq.offer(new int[] {nextIdx, currTotalCost + nextCost});
                }
            }
        }
        return -1;
    }
}
// @lc code=end

// 隣接リストの中身：隣接ノード、そこへのコスト
// pqの中身：点、そこに行くまでの累計コスト
