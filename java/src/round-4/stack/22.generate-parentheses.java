/*
 * @lc app=leetcode id=22 lang=java
 *
 * [22] Generate Parentheses
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backTrack(result, "", 0, 0, n);
        return result;
    }

    private void backTrack(List<String> result, String curr, int left, int right, int n) {
        if (left + right == 2 * n) {
            result.add(curr);
            return;
        }
        if (left < n) {
            backTrack(result, curr + "(", left + 1, right, n);
        }
        if (right < left) {
            backTrack(result, curr + ")", left, right + 1, n);
        }
    }
}
// @lc code=end

