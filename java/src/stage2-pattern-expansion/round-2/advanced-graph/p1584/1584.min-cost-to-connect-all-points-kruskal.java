/*
 * @lc app=leetcode id=1584 lang=java
 *
 * [1584] Min Cost to Connect All Points
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Collections;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        List<int[]> edges = new ArrayList<>();
        int n = points.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int cost = Math.abs(points[i][0] - points[j][0])
                        + Math.abs(points[i][1] - points[j][1]);
                edges.add(new int[] {i, j, cost});
            }
        }
        Collections.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
        int[] parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;
        int totalCost = 0, edgesConnected = 0;

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int cost = edge[2];
            int rootU = find(parent, u);
            int rootV = find(parent, v);
            if (rootU == rootV)
                continue;
            parent[rootU] = rootV;
            totalCost += cost;
            edgesConnected++;
            if (edgesConnected == n - 1)
                return totalCost;
        }
        return totalCost;
    }

    private int find(int[] parent, int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent, parent[i]);
    }
}
// @lc code=end

