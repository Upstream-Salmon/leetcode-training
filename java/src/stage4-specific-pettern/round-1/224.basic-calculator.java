/*
 * @lc app=leetcode id=224 lang=java
 *
 * [224] Basic Calculator
 */

// @lc code=start
class Solution {
    public int calculate(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        var stack = new ArrayDeque<Integer>(s.length());
        int res = 0, currNum = 0, sign = 1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                currNum = currNum * 10 + c - '0';
            } else if (c == '+') {
                res += currNum * sign;
                currNum = 0;
                sign = 1;
            } else if (c == '-') {
                res += currNum * sign;
                currNum = 0;
                sign = -1;
            } else if (c == '(') {
                stack.push(res);
                stack.push(sign);
                res = 0;
                sign = 1;
            } else if (c == ')') {
                res += sign * currNum;
                res = res * stack.pop() + stack.pop();
                currNum = 0;
            }
        }
        if (currNum != 0) {
            res += currNum * sign;
        }
        return res;
    }
}
// @lc code=end

