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
        backtrack(0, candidates, target, curr, result);
        return result;
    }

    private void backtrack(int idx, int[] candidates, int target, List<Integer> curr,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        if (target < 0 || idx == candidates.length)
            return;

        curr.add(candidates[idx]);
        backtrack(idx, candidates, target - candidates[idx], curr, result);

        curr.remove(curr.size() - 1);
        backtrack(idx + 1, candidates, target, curr, result);
    }
}
// @lc code=end

