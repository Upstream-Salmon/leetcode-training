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
        backtrack(0, nums, curr, result);
        return result;
    }

    private void backtrack(int idx, int[] nums, List<Integer> curr, List<List<Integer>> result) {
        if (idx == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        backtrack(idx + 1, nums, curr, result);

        curr.remove(curr.size() - 1);
        backtrack(idx + 1, nums, curr, result);
    }
}
// @lc code=end

