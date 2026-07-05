/*
 * @lc app=leetcode id=39 lang=java
 *
 * [39] Combination Sum
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, 0, target, curr, result);
        return result;
    }

    private void backtrack(int[] candidates, int i, int target, List<Integer> curr,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int j = i; j < candidates.length; j++) {
            if (candidates[j] > target)
                break;
            curr.add(candidates[j]);
            backtrack(candidates, j, target - candidates[j], curr, result);
            curr.remove(curr.size() - 1);
        }
    }
}
// @lc code=end

