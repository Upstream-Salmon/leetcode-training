/*
 * @lc app=leetcode id=39 lang=java
 *
 * [39] Combination Sum
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        backtrack(candidates, 0, target, curr, result);
        return result;
    }

    private void backtrack(int[] candidates, int i, int target, List<Integer> curr,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        if (target < 0 || i == candidates.length) {
            return;
        }
        curr.add(candidates[i]);
        backtrack(candidates, i, target - candidates[i], curr, result);
        curr.remove(curr.size() - 1);
        backtrack(candidates, i + 1, target, curr, result);
    }
}
// @lc code=end

