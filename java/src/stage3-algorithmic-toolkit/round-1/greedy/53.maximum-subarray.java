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
        int maxStart = 0, maxEnd = 0, currStart = 0;
        for (int i = 1; i < nums.length; i++) {
            if (currSum < 0) {
                currSum = nums[i];
                currStart = i;
            } else {
                currSum += nums[i];
            }

            if (maxSum < currSum) {
                maxSum = currSum;
                maxStart = currStart;
                maxEnd = i;
            }
        }
        return maxSum;
    }
}
// @lc code=end

