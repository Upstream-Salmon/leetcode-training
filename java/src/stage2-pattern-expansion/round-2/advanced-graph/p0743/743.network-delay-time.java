/*
 * @lc app=leetcode id=743 lang=java
 *
 * [743] Network Delay Time
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++)
            adj.add(new ArrayList<>());
        for (int[] time : times) {
            int u = time[0];
            int v = time[1];
            int cost = time[2];
            adj.get(u).add(new int[] {v, cost});
        }
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[] {k, 0});
        dist[k] = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currNode = curr[0];
            int currDist = curr[1];
            if (currDist > dist[currNode])
                continue;
            for (int[] next : adj.get(currNode)) {
                int nextNode = next[0];
                int nextCost = next[1];
                if (dist[nextNode] > nextCost + currDist) {
                    dist[nextNode] = nextCost + currDist;
                    pq.offer(new int[] {nextNode, dist[nextNode]});
                }
            }
        }
        int farestDist = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            farestDist = Math.max(farestDist, dist[i]);
        }
        return farestDist;
    }
}
// @lc code=end

