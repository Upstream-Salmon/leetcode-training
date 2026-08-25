/*
 * @lc app=leetcode id=227 lang=java
 *
 * [227] Basic Calculator II
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int currNum = 0, len = s.length();
        char operation = '+';
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                currNum = currNum * 10 + (c - '0');
            }
            if (!Character.isDigit(c) && !Character.isWhitespace(c) || i == len - 1) {
                switch (operation) {
                    case '+':
                        stack.push(currNum);
                        break;
                    case '-':
                        stack.push(-currNum);
                        break;
                    case '*':
                        stack.push(stack.pop() * currNum);
                        break;
                    case '/':
                        stack.push(stack.pop() / currNum);
                        break;
                }
                operation = c;
                currNum = 0;
            }
        }
        int res = 0;
        while (!stack.isEmpty()) {
            res += stack.pop();
        }
        return res;
    }
}
// @lc code=end

