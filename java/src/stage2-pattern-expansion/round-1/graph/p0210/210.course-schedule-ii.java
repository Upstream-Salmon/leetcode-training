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
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] pre : prerequisites) {
            int prevCourse = pre[1];
            int nextCourse = pre[0];
            adj.get(prevCourse).add(nextCourse);
        }

        int[] visited = new int[numCourses];
        int[] result = new int[numCourses];
        int[] index = {numCourses - 1};
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(i, adj, visited, result, index)) {
                return new int[0];
            }
        }
        return result;
    }

    private boolean hasCycle(int course, List<List<Integer>> adj, int[] visited, int[] result,
            int[] index) {
        if (visited[course] == 1)
            return true;
        if (visited[course] == 2)
            return false;
        visited[course] = 1;
        for (int nextCourse : adj.get(course)) {
            if (hasCycle(nextCourse, adj, visited, result, index)) {
                return true;
            }
        }
        visited[course] = 2;
        result[index[0]--] = course;
        return false;
    }
}
// @lc code=end

