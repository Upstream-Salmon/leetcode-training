/*
 * @lc app=leetcode id=684 lang=java
 *
 * [684] Redundant Connection
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        int n = edges.length;
        for (int i = 0; i <= n; i++)
            adj.add(new ArrayList<>());
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            boolean[] visited = new boolean[n + 1];
            if (hasCycle(adj, u, v, -1, visited)) {
                return new int[] {u, v};
            }
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return new int[0];
    }

    private boolean hasCycle(List<List<Integer>> adj, int curr, int target, int parent,
            boolean[] visited) {
        if (curr == target)
            return true;
        visited[curr] = true;
        for (int next : adj.get(curr)) {
            if (next == parent)
                continue;
            if (!visited[next]) {
                if (hasCycle(adj, next, target, curr, visited))
                    return true;
            }
        }
        return false;
    }
}
// @lc code=end

