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
        Deque<Integer> stack = new ArrayDeque<>();
        int totalNum = 0, currNum = 0, sign = 1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                currNum = currNum * 10 + (c - '0');
            } else if (c == '+') {
                totalNum += currNum * sign;
                currNum = 0;
                sign = 1;
            } else if (c == '-') {
                totalNum += currNum * sign;
                currNum = 0;
                sign = -1;
            } else if (c == '(') {
                stack.push(totalNum);
                stack.push(sign);
                totalNum = 0;
                currNum = 0;
                sign = 1;
            } else if (c == ')') {
                totalNum += currNum * sign;
                int prevSign = stack.pop();
                int prevTotal = stack.pop();
                totalNum = totalNum * prevSign + prevTotal;
                currNum = 0;
                sign = 1;
            }
        }
        totalNum += currNum * sign;
        return totalNum;
    }
}
// @lc code=end

// 1 + 10 - (2 - 1) - 10
// i : 0
// stack[] totalNum : 0 currNum : 1 sign 1:
// i : 2
// stack[] totalNum : 1 currNum : 0 sign 1:
// i : 4
// stack[] totalNum : 1 currNum : 1 sign 1:
// i : 5
// stack[] totalNum : 1 currNum : 10 sign 1:
// i : 7
// stack[] totalNum : 11 currNum : 0 sign -1:
// i : 9 (
// stack[11, -1] totalNum : 0 currNum : 0 sign : 1
// i : 10
// stack[11, -1] totalNum : 0 currNum : 2 sign : 1
// i : 12 -
// stack[11, -1] totalNum : 2 currNum : 0 sign : -1
// i : 14 '1'
// stack[11, -1] totalNum : 2 currNum : 1 sign : -1
// i : 15 ')' totalNum : 1 prevSign : -1, prevTotal : 11
// stack[] totalNum : 10 currNum : 0 sign : 1
// i : 17
// stack[] totalNum : 10 currNum : 0 sign : -1
// i : 19
// stack[] totalNum : 10 currNum : 1 sign : -1
// i : 20
// stack[] totalNum : 10 currNum : 10 sign : -1
// 0;
// return 0;
