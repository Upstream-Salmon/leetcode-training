/*
 * @lc app=leetcode id=684 lang=java
 *
 * [684] Redundant Connection
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        int[] rank = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            int rootU = find(u, parent), rootV = find(v, parent);
            if (rootU == rootV) {
                return edge;
            }
            if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else {
                parent[rootU] = rootV;
                rank[rootV]++;
            }
        }
        return new int[0];
    }

    private int find(int curr, int[] parent) {
        if (parent[curr] == curr)
            return curr;
        return parent[curr] = find(parent[curr], parent);
    }
}
// @lc code=end

