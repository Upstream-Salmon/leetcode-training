class Solution {
    public int countComponents(int n, int[][] edges) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
        int groupCount = n;
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int rootU = find(u, parent);
            int rootV = find(v, parent);
            if (rootU == rootV) {
                continue;
            }
            if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else {
                parent[rootU] = rootV;
                rank[rootV]++;
            }
            groupCount--;
        }
        return groupCount;
    }

    private int find(int curr, int[] parent) {
        if (curr == parent[curr]) {
            return curr;
        }
        return parent[curr] = find(parent[curr], parent);
    }
}
