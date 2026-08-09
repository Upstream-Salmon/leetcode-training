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
        boolean isNegative = (dividend > 0 && divisor < 0) || (dividend < 0 && divisor > 0);
        int negDividend = (dividend > 0) ? -dividend : dividend;
        int negDivisor = (divisor > 0) ? -divisor : divisor;
        int quotient = 0;
        while (negDividend <= negDivisor) {
            int currDivisor = negDivisor;
            int multiple = 1;
            while (currDivisor >= (Integer.MIN_VALUE >> 1) && negDividend <= (currDivisor << 1)) {
                currDivisor <<= 1;
                multiple <<= 1;
            }
            negDividend -= currDivisor;
            quotient += multiple;
        }
        return isNegative ? -quotient : quotient;
    }
}
// @lc code=end

