/*
 * @lc app=leetcode id=91 lang=java
 *
 * [91] Decode Ways
 */

// @lc code=start
class Solution {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '0')
            return 0;
        int n = s.length();
        int prev2 = 1, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int one = s.charAt(i - 1) - '0';
            int curr = 0;
            if (one >= 1 && one <= 9) {
                curr += prev1;
            }
            int ten = s.charAt(i - 2) - '0';
            int total = ten * 10 + one;
            if (total >= 10 && total <= 26) {
                curr += prev2;
            }
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
// @lc code=end
