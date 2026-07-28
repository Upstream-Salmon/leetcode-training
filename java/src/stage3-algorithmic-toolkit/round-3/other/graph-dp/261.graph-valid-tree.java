class Solution {
    public boolean validTree(int n, int[][] edges) {

        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            int rootU = find(u, parent), rootV = find(v, parent);
            if (rootU == rootV) {
                return false;
            }
            if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }
            n--;
        }
        return n == 1;
    }

    private int find(int node, int[] parent) {
        if (node == parent[node]) {
            return node;
        }
        return parent[node] = find(parent[node], parent);
    }
}
