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
        int maxLeft = 0, minLeft = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '(':
                    maxLeft++;
                    minLeft++;
                    break;
                case ')':
                    maxLeft--;
                    minLeft--;
                    break;
                case '*':
                    maxLeft++;
                    minLeft--;
                    break;
                default:
                    break;
            }
            if (maxLeft < 0) {
                return false;
            }
            if (minLeft < 0) {
                minLeft = 0;
            }
        }
        return minLeft == 0;
    }
}
// @lc code=end

