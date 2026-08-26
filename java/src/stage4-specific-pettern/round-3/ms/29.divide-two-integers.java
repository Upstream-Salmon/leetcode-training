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
        int quotient = 0;
        int sign = (dividend > 0 ^ divisor > 0) ? -1 : 1;
        long dvd = Math.abs((long) dividend);
        long dvs = Math.abs((long) divisor);
        while (dvd >= dvs) {
            long temp = dvs;
            int num = 1;
            while (dvd >= temp << 1) {
                temp <<= 1;
                num <<= 1;
            }
            dvd -= temp;
            quotient += num;
        }
        return sign * quotient;
    }
}
// @lc code=end

