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
        int[] state = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (hasCycle(i, adj, state)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean hasCycle(int curr, List<List<Integer>> adj, int[] state) {
        if (state[curr] == 1)
            return true;
        if (state[curr] == 2)
            return false;
        state[curr] = 1;
        for (int next : adj.get(curr)) {
            if (hasCycle(next, adj, state))
                return true;
        }
        state[curr] = 2;
        return false;
    }
}
// @lc code=end

