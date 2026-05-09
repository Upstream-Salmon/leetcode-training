/*
 * @lc app=leetcode id=209 lang=java
 *
 * [209] Minimum Size Subarray Sum
 */

// @lc code=start
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        int left = 0, winCount = 0, minLen = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            winCount += nums[i];
            while (winCount >= target) {
                minLen = Math.min(minLen, i - left + 1);
                winCount -= nums[left++];
            }
        }
        return minLen != Integer.MAX_VALUE ? minLen : 0;
    }
}
// @lc code=end

