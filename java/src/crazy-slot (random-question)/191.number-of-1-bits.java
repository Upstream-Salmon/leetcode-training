/*
 * @lc app=leetcode id=191 lang=java
 *
 * [191] Number of 1 Bits
 */

// @lc code=start
class Solution {
    public int hammingWeight(int n) {
        int countOfBits = 0;
        for (int i = 0; i < 32; i++) {
            int bit = (n & 1);
            if (bit == 1) {
                countOfBits++;
            }
            n >>>= 1;
        }
        return countOfBits;
    }
}
// @lc code=end

