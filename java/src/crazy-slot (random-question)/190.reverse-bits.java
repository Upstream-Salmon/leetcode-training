/*
 * @lc app=leetcode id=190 lang=java
 *
 * [190] Reverse Bits
 */

// @lc code=start
class Solution {
    public int reverseBits(int n) {
        int x = 0;
        for (int i = 0; i < 32; i++) {
            int bit = (n & 1);
            x <<= 1;
            x |= bit;
            n >>>= 1;
        }
        return x;
    }
}
// @lc code=end

