/*
 * @lc app=leetcode id=678 lang=java
 *
 * [678] Valid Parenthesis String
 */

// @lc code=start
class Solution {
    public boolean checkValidString(String s) {
        if (s == null) {
            return false;
        }
        int maxLeftParenthesis = 0;
        int minLeftParenthesis = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                maxLeftParenthesis++;
                minLeftParenthesis++;
            } else if (c == ')') {
                maxLeftParenthesis--;
                minLeftParenthesis--;
            } else if (c == '*') {
                maxLeftParenthesis++;
                minLeftParenthesis--;
            }
            if (maxLeftParenthesis < 0) {
                return false;
            }
            if (minLeftParenthesis < 0) {
                minLeftParenthesis = 0;
            }
        }
        return minLeftParenthesis == 0;
    }
}
// @lc code=end

