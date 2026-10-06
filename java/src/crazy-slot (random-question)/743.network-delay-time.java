/*
 * @lc app=leetcode id=743 lang=java
 *
 * [743] Network Delay Time
 */

// @lc code=start

import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>(n);
        for (int[] time : times) {
            int u = time[0], v = time[1], w = time[2];
            adj.computeIfAbsent(u, l -> new ArrayList<>()).add(new int[] {v, w});
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[] {k, 0});
        boolean[] visited = new boolean[n + 1];
        int count = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0], currTotalCost = curr[1];
            List<int[]> nextList = adj.get(node);
            if (visited[node]) {
                continue;
            }
            visited[node] = true;
            count++;
            if (count == n) {
                return currTotalCost;
            }
            if (nextList == null) {
                continue;
            }
            for (int[] next : nextList) {
                int nextNode = next[0], nextCost = next[1];
                pq.offer(new int[] {nextNode, currTotalCost + nextCost});
            }
        }
        return -1;
    }
}
// @lc code=end

// adj OE
// PQ O(V + E)

// SC adj -> O(V + E), pq , OV


// 2 -> {3, 1}, {1, 1}
// 3 -> {4, 1}

// pq {2, 0}
// visited -> false;
// count = 0;

// int[]{2, 0}
// visited[2] -> true
// count = 1
// {3, 1} -> pq {3, 1}
// {1, 1} -> pq {3, 1}, {1, 1}
// pop(3, 1);
// count = 2,
// visited[3] = true;
// {4, 1} -> pq{1, 1} {4, 2},
// count = 3 visited[1];
// {4, 2}
// count = 4,
// return 2
