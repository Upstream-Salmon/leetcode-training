/*
 * @lc app=leetcode id=1584 lang=java
 *
 * [1584] Min Cost to Connect All Points
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        List<int[]> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int cost = Math.abs(points[i][0] - points[j][0])
                        + Math.abs(points[i][1] - points[j][1]);
                edges.add(new int[] {i, j, cost});
            }
        }
        Collections.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
        int totalCost = 0, edgeConnected = 0;
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int rootU = find(u, parent);
            int rootV = find(v, parent);
            if (rootU == rootV)
                continue;
            if (rank[rootU] > rank[rootV]) {
                parent[rootV] = parent[rootU];
            } else if (rank[rootV] > rank[rootU]) {
                parent[rootU] = parent[rootV];
            } else {
                parent[rootU] = parent[rootV];
                rank[rootV]++;
            }
            totalCost += edge[2];
            edgeConnected++;
            if (edgeConnected == n - 1)
                return totalCost;
        }
        return totalCost;
    }

    private int find(int curr, int[] parent) {
        if (parent[curr] == curr)
            return curr;
        return parent[curr] = find(parent[curr], parent);
    }
}
// @lc code=end

