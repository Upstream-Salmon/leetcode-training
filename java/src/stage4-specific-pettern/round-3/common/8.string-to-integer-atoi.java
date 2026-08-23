/*
 * @lc app=leetcode id=8 lang=java
 *
 * [8] String to Integer (atoi)
 */

// @lc code=start
class Solution {
    public int myAtoi(String s) {
        if (s == null || s.isBlank()) {
            return 0;
        }
        int sLen = s.length(), sign = 1, num = 0;
        int i = 0;
        while (i < sLen && s.charAt(i) == ' ') {
            i++;
        }
        if (i == sLen) {
            return 0;
        }
        if (s.charAt(i) == '+') {
            i++;
        } else if (s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        while (i < sLen && '0' <= s.charAt(i) && s.charAt(i) <= '9') {
            int digit = s.charAt(i) - '0';
            if (num > Integer.MAX_VALUE / 10 || num == Integer.MAX_VALUE / 10 && digit > 7) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            num = num * 10 + digit;
            i++;
        }

        return sign * num;
    }
}
// @lc code=end

