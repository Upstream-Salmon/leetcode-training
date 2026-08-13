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
        Deque<Integer> numStack = new ArrayDeque<>();
        Deque<StringBuilder> strStack = new ArrayDeque<>();
        StringBuilder currStr = new StringBuilder();
        int currNum = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                currNum = currNum * 10 + (c - '0');
            } else if (c == '[') {
                numStack.push(currNum);
                strStack.push(currStr);
                currNum = 0;
                currStr = new StringBuilder();
            } else if (c == ']') {
                StringBuilder prevStr = strStack.pop();
                int repeatTime = numStack.pop();
                for (int j = 0; j < repeatTime; j++) {
                    prevStr.append(currStr);
                }
                currStr = prevStr;
                currNum = 0;
            } else {
                currStr.append(c);
            }
        }
        return currStr.toString();
    }
}
// @lc code=end

