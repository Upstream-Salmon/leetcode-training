/*
 * @lc app=leetcode id=210 lang=java
 *
 * [210] Course Schedule II
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] order = new int[numCourses];
        for (int i = 0; i < numCourses; i++)
            adj.add(new ArrayList<>());
        for (int[] pre : prerequisites)
            adj.get(pre[1]).add(pre[0]);
        int[] visited = new int[numCourses];
        int[] idx = {numCourses - 1};
        for (int i = 0; i < numCourses; i++) {
            if (visited[i] == 0) {
                if (hasCycle(adj, i, order, visited, idx)) {
                    return new int[0];
                }
            }
        }
        return order;
    }

    private boolean hasCycle(List<List<Integer>> adj, int curr, int[] order, int[] visited,
            int[] idx) {
        if (visited[curr] == 1)
            return true;
        if (visited[curr] == 2)
            return false;
        visited[curr] = 1;
        for (int next : adj.get(curr)) {
            if (hasCycle(adj, next, order, visited, idx))
                return true;
        }
        visited[curr] = 2;
        order[idx[0]] = curr;
        idx[0]--;
        return false;
    }
}
// @lc code=end

