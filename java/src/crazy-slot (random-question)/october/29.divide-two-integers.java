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
        int sign = (dividend > 0 ^ divisor > 0) ? -1 : 1;
        long dvd = Math.abs((long) dividend);
        long dvs = Math.abs((long) divisor);
        int quotient = 0;
        while (dvd >= dvs) {
            int currQuotient = 1;
            long acm = dvs;
            while (dvd >= acm << 1) {
                currQuotient <<= 1;
                acm <<= 1;
            }
            quotient += currQuotient;
            dvd -= acm;
        }
        return sign * quotient;
    }
}
// @lc code=end

