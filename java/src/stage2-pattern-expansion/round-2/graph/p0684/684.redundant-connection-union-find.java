/*
 * @lc app=leetcode id=684 lang=java
 *
 * [684] Redundant Connection
 */

// @lc code=start
class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        for (int i = 1; i <= n; i++)
            parent[i] = i;
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int rootU = find(u, parent);
            int rootV = find(v, parent);
            if (rootU == rootV)
                return new int[] {u, v};
            parent[rootU] = rootV;
        }
        return new int[0];
    }

    private int find(int i, int[] parent) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent[i], parent);
    }
}
// @lc code=end

