package stack.p0022;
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
        backtrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder sb, int left, int right, int n) {
        if (left == n && right == n) {
            result.add(sb.toString());
        }
        if (left < n) {
            sb.append("(");
            backtrack(result, sb, left + 1, right, n);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (right < left) {
            sb.append(")");
            backtrack(result, sb, left, right + 1, n);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
// @lc code=end
