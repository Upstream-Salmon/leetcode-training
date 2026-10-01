/*
 * @lc app=leetcode id=209 lang=java
 *
 * [209] Minimum Size Subarray Sum
 */

// @lc code=start
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int winSum = 0;
        int minWinSize = n + 1;
        int left = 0;
        for (int i = 0; i < n; i++) {
            winSum += nums[i];
            while (winSum >= target) {
                minWinSize = Math.min(minWinSize, i - left + 1);
                winSum -= nums[left++];
            }
        }
        return minWinSize == n + 1 ? 0 : minWinSize;
    }
}
// @lc code=end

