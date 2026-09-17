/*
 * @lc app=leetcode id=29 lang=java
 *
 * [29] Divide Two Integers
 */

// @lc code=start
class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        long dvd = Math.abs((long) dividend);
        long dvs = Math.abs((long) divisor);
        int sign = (dividend > 0) ^ (divisor > 0) ? -1 : 1;
        int quotient = 0;
        while (dvd >= dvs) {
            long tempDvs = dvs;
            int tempQuotient = 1;
            while (dvd >= tempDvs << 1) {
                tempDvs <<= 1;
                tempQuotient <<= 1;
            }
            quotient += tempQuotient;
            dvd -= tempDvs;
        }
        return sign * quotient;
    }
}
// @lc code=end

