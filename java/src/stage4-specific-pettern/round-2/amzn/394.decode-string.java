/*
 * @lc app=leetcode id=394 lang=java
 *
 * [394] Decode String
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String decodeString(String s) {
        Deque<StringBuilder> stack = new ArrayDeque<>();
        Deque<Integer> repeatStack = new ArrayDeque<>();
        StringBuilder currSb = new StringBuilder();
        int currNum = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                currNum = currNum * 10 + (c - '0');
            } else if (c == '[') {
                stack.push(currSb);
                repeatStack.push(currNum);
                currSb = new StringBuilder();
                currNum = 0;
            } else if (c == ']') {
                int repeat = repeatStack.pop();
                StringBuilder prev = stack.pop();
                for (int j = 0; j < repeat; j++) {
                    prev.append(currSb);
                }
                currSb = prev;
                currNum = 0;
            } else {
                currSb.append(c);
            }
        }
        return currSb.toString();
    }
}
// @lc code=end

