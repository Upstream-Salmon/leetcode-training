/*
 * @lc app=leetcode id=118 lang=java
 *
 * [118] Pascal's Triangle
 */

// @lc code=start

import java.util.*;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(List.of(1));
        for (int i = 1; i < numRows; i++) {
            List<Integer> prev = res.get(i - 1);
            List<Integer> curr = new ArrayList<>();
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

// n:4
// 1
// 1, 1
// 1, 2, 1
// 1, 3,3,1

// i:1 j:0
// i:1 j:1
// i:2 j:0
// i:2 j:1 res(1).get(0) + res(1).get(1) = 1 + 1 = 2
// i:2 j:2
// i:3 j:0 ->1
// i:3 j:1
// i:3 j:2
// i:3 j:3

// n:1
// 1