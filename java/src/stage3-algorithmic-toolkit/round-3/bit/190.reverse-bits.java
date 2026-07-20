/*
 * @lc app=leetcode id=190 lang=java
 *
 * [190] Reverse Bits
 */

// @lc code=start
class Solution {
    public int reverseBits(int n) {
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            ans <<= 1;
            int lastBitOfN = (n & 1);
            ans = ans | lastBitOfN;
            n >>>= 1;
        }
        return ans;
    }
}
// @lc code=end

