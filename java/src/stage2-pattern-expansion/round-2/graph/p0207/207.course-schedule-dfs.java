/*
 * @lc app=leetcode id=207 lang=java
 *
 * [207] Course Schedule
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++)
            adj.add(new ArrayList<>());
        for (int[] pre : prerequisites)
            adj.get(pre[1]).add(pre[0]);
        int[] visited = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(adj, i, visited))
                return false;
        }
        return true;
    }

    private boolean hasCycle(List<List<Integer>> adj, int curr, int[] visited) {
        if (visited[curr] == 1)
            return true;
        if (visited[curr] == 2)
            return false;
        visited[curr] = 1;
        for (int next : adj.get(curr)) {
            if (hasCycle(adj, next, visited))
                return true;
        }
        visited[curr] = 2;
        return false;
    }
}
// @lc code=end

