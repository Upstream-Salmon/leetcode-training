/*
 * @lc app=leetcode id=678 lang=java
 *
 * [678] Valid Parenthesis String
 */

// @lc code=start
class Solution {
    public boolean checkValidString(String s) {
        int cmax = 0, cmin = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                cmax++;
                cmin++;
            } else if (c == ')') {
                cmax--;
                cmin--;
            } else {
                cmax++;
                cmin--;
            }
            if (cmax < 0) {
                return false;
            }
            if (cmin < 0) {
                cmin = 0;
            }
        }
        return cmin == 0;
    }
}
// @lc code=end

