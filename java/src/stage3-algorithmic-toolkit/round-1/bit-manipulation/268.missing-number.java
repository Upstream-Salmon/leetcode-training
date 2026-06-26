/*
 * @lc app=leetcode id=268 lang=java
 *
 * [268] Missing Number
 */

// @lc code=start
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int xorSum = n;
        for (int i = 0; i < n; i++) {
            xorSum ^= i ^ nums[i];
        }
        return xorSum;
    }
}
// @lc code=end

