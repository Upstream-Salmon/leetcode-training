/*
 * @lc app=leetcode id=796 lang=java
 *
 * [796] Rotate String
 */

// @lc code=start
class Solution {
    public boolean rotateString(String s, String goal) {
        if (s == null || goal == null || s.length() != goal.length()) {
            return false;
        }
        int len = s.length();
        for (int start = 0; start < len; start++) {
            int j;
            for (j = 0; j < len; j++) {
                if (goal.charAt(j) != s.charAt((start + j) % len)) {
                    break;
                }
            }
            if (j == len) {
                return true;
            }
        }
        return false;
    }
}
// @lc code=end

