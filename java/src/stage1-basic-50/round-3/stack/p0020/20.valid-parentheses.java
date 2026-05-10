/*
 * @lc app=leetcode id=20 lang=java
 *
 * [20] Valid Parentheses
 */

// @lc code=start

import java.util.*;

class Solution {
    private static final int ASCII_SIZE = 128;

    public boolean isValid(String s) {
        if (s == null || s.length() % 2 != 0)
            return false;
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> stack.push(')');
                case '{' -> stack.push('}');
                case '[' -> stack.push(']');
                default -> {
                    if (stack.isEmpty() || stack.pop() != c)
                        return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
// @lc code=end

