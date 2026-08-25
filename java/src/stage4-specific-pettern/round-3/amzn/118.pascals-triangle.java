/*
 * @lc app=leetcode id=118 lang=java
 *
 * [118] Pascal's Triangle
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>(numRows);
        if (numRows == 0) {
            return res;
        }
        res.add(new ArrayList<>(List.of(1)));
        for (int i = 1; i < numRows; i++) {
            List<Integer> curr = new ArrayList<>(i + 1);
            List<Integer> prev = res.get(i - 1);
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    curr.add(1);
                } else {
                    curr.add(prev.get(j - 1) + prev.get(j));
                }
            }
            res.add(curr);
        }
        return res;
    }
}
// @lc code=end

