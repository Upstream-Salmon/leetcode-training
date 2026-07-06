/*
 * @lc app=leetcode id=40 lang=java
 *
 * [40] Combination Sum II
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, 0, target, curr, result);
        return result;
    }

    private void backtrack(int[] candidates, int start, int target, List<Integer> curr,
            List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        if (target < 0) {
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > target)
                break;
            if (i > start && candidates[i] == candidates[i - 1])
                continue;
            curr.add(candidates[i]);
            backtrack(candidates, i + 1, target - candidates[i], curr, result);
            curr.remove(curr.size() - 1);
        }
    }
}
// @lc code=end

