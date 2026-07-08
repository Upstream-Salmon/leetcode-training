/*
 * @lc app=leetcode id=137 lang=java
 *
 * [137] Single Number II
 */

// @lc code=start
class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            int bitSum = 0;
            for (int num : nums) {
                if (((num >> i) & 1) == 1) {
                    bitSum++;
                }
            }
            if (bitSum % 3 != 0) {
                ans |= (1 << i);
            }
        }
        return ans;
    }
}
// @lc code=end

