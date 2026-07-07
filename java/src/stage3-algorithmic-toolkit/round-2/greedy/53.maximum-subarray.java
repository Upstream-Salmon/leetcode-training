/*
 * @lc app=leetcode id=53 lang=java
 *
 * [53] Maximum Subarray
 */

// @lc code=start
class Solution {
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        int maxSum = nums[0], currSum = nums[0];
        int maxSt = 0, maxEnd = 0, currSt = 0;
        for (int i = 1; i < nums.length; i++) {
            if (currSum < 0) {
                currSum = nums[i];
                currSt = i;
            } else {
                currSum += nums[i];
            }
            if (maxSum < currSum) {
                maxSum = currSum;
                maxSt = currSt;
                maxEnd = i;
            }
        }
        return maxSum;
    }
}
// @lc code=end

