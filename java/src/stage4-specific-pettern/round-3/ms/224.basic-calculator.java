/*
 * @lc app=leetcode id=224 lang=java
 *
 * [224] Basic Calculator
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int calculate(String s) {
        if (s == null || s.isBlank()) {
            return 0;
        }
        Deque<Integer> stack = new ArrayDeque<>();
        int res = 0, currNum = 0, sign = 1;
        for (char c : s.toCharArray()) {
            switch (c) {
                case ' ':
                    break;
                case '+':
                case '-':
                    res += currNum * sign;
                    sign = (c == '+') ? 1 : -1;
                    currNum = 0;
                    break;
                case '(':
                    stack.push(res);
                    stack.push(sign);
                    sign = 1;
                    res = 0;
                    currNum = 0;
                    break;
                case ')':
                    res += sign * currNum;
                    res *= stack.pop();
                    res += stack.pop();
                    currNum = 0;
                    sign = 0;
                    break;
                default:
                    if (Character.isDigit(c)) {
                        int digit = c - '0';
                        currNum = currNum * 10 + digit;
                    } else {
                        throw new IllegalArgumentException("Invalid character encounterd:" + c);
                    }
                    break;
            }
        }
        if (currNum != 0) {
            res += currNum * sign;
        }
        return res;
    }
}
// @lc code=end

