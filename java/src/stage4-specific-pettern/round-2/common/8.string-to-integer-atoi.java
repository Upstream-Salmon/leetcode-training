/*
 * @lc app=leetcode id=8 lang=java
 *
 * [8] String to Integer (atoi)
 */

// @lc code=start
class Solution {
    public int myAtoi(String s) {
        int sLen = s.length();
        int res = 0, sign = 1;
        int i = 0;
        while (i < sLen && s.charAt(i) == ' ') {
            i++;
        }
        if (i < sLen && s.charAt(i) == '+') {
            i++;
        } else if (i < sLen && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        while (i < sLen && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';
            if (res > Integer.MAX_VALUE / 10 || res == Integer.MAX_VALUE / 10 && digit > 7) {
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            res = res * 10 + digit;
            i++;
        }
        return sign * res;
    }
}
// @lc code=end
