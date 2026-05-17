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
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] pre : prerequisites) {
            int nextCource = pre[0];
            int preCource = pre[1];
            adj.get(preCource).add(nextCource);
        }
        int[] visited = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (visited[i] == 0) {
                if (hasCycle(i, adj, visited))
                    return false;
            }
        }
        return true;
    }

    private boolean hasCycle(int course, List<List<Integer>> adj, int[] visited) {
        if (visited[course] == 1)
            return true;
        if (visited[course] == 2)
            return false;
        visited[course] = 1;
        for (int nextCource : adj.get(course)) {
            if (hasCycle(nextCource, adj, visited)) {
                return true;
            }
        }
        visited[course] = 2;
        return false;
    }
}
// @lc code=end

