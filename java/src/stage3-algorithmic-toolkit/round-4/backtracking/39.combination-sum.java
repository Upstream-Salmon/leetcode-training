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
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, 0, target, res, curr);
        return res;
    }

    private void backtrack(int[] candidates, int start, int target, List<List<Integer>> res,
            List<Integer> curr) {
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > target) {
                break;
            }
            curr.add(candidates[i]);
            backtrack(candidates, i, target - candidates[i], res, curr);
            curr.remove(curr.size() - 1);
        }
    }
}
// @lc code=end

