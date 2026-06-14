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
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] time : times) {
            int u = time[0];
            int v = time[1];
            int w = time[2];
            adj.get(u).add(new int[] {v, w});
        }
        boolean[] visited = new boolean[n + 1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[] {k, 0});
        int maxCount = 0, connectedCount = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currNode = curr[0], currTotalCost = curr[1];
            if (visited[currNode])
                continue;
            visited[currNode] = true;
            connectedCount++;
            maxCount = currTotalCost;
            for (int[] next : adj.get(currNode)) {
                int nextNode = next[0], nextCost = next[1];
                pq.offer(new int[] {nextNode, currTotalCost + nextCost});
            }
        }
        return connectedCount == n ? maxCount : -1;
    }
}
// @lc code=end

// pqの中身：点、ソースからのコスト。
