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
        if (s == null || s.length() == 0) {
            return "";
        }
        int len = s.length();
        Deque<StringBuilder> strStack = new ArrayDeque<>();
        Deque<Integer> intStack = new ArrayDeque<>();
        int currNum = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                currNum = currNum * 10 + c - '0';
            } else if (c == '[') {
                strStack.push(sb);
                sb = new StringBuilder();
                intStack.push(currNum);
                currNum = 0;
            } else if (c == ']') {
                int repeatTime = intStack.pop();
                StringBuilder tempSb = new StringBuilder();
                for (int j = 0; j < repeatTime; j++) {
                    tempSb.append(sb);
                }
                sb = strStack.pop().append(tempSb);
            } else if (c >= 'a' && c <= 'z') {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
// @lc code=end

