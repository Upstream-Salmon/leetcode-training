/*
 * @lc app=leetcode id=210 lang=java
 *
 * [210] Course Schedule II
 */

// @lc code=start
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] pre : prerequisites) {
            adj.get(pre[1]).add(pre[0]);
        }
        int[] state = new int[numCourses];
        int[] result = new int[numCourses];
        int[] idx = {numCourses - 1};
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(adj, i, state, result, idx)) {
                return new int[0];
            }
        }
        return result;
    }

    private boolean hasCycle(List<List<Integer>> adj, int curr, int[] state, int[] result,
            int[] idx) {
        if (state[curr] == 1)
            return true;
        if (state[curr] == 2)
            return false;
        state[curr] = 1;
        for (int next : adj.get(curr)) {
            if (hasCycle(adj, next, state, result, idx)) {
                return true;
            }
        }
        result[idx[0]--] = curr;
        state[curr] = 2;
        return false;
    }
}
// @lc code=end

