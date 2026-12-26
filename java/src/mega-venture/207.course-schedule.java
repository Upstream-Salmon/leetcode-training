/*
 * @lc app=leetcode id=207 lang=java
 *
 * [207] Course Schedule
 */

// @lc code=start

import java.util.*;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] pre : prerequisites) {
            int u = pre[0];
            int v = pre[1];
            adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
            indegree[u]++;
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }
        int done = 0;
        while (!q.isEmpty()) {
            int curr = q.poll();
            done++;
            if (adj.get(curr) == null) {
                continue;
            }
            for (int next : adj.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }
        return done == numCourses;
    }
}
// @lc code=end
