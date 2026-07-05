/*
 * @lc app=leetcode id=78 lang=java
 *
 * [78] Subsets
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        backtracking(nums, 0, curr, result);
        return result;
    }

    private void backtracking(int[] nums, int i, List<Integer> curr, List<List<Integer>> result) {
        if (i == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[i]);
        backtracking(nums, i + 1, curr, result);
        curr.remove(curr.size() - 1);
        backtracking(nums, i + 1, curr, result);
    }
}
// @lc code=end

