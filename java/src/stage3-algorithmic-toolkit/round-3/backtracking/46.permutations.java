/*
 * @lc app=leetcode id=46 lang=java
 *
 * [46] Permutations
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        backtracking(nums, visited, curr, result);
        return result;
    }

    private void backtracking(int[] nums, boolean[] visited, List<Integer> curr,
            List<List<Integer>> result) {
        if (curr.size() == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {
                curr.add(nums[i]);
                visited[i] = true;
                backtracking(nums, visited, curr, result);
                curr.remove(curr.size() - 1);
                visited[i] = false;
            }
        }
    }
}
// @lc code=end

