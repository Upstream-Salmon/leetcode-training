/*
 * @lc app=leetcode id=209 lang=java
 *
 * [209] Minimum Size Subarray Sum
 */

// @lc code=start
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int left = 0;
        int winSum = 0, minLen = n + 1;
        for (int right = 0; right < n; right++) {
            winSum += nums[right];
            while (winSum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                winSum -= nums[left];
                left++;
            }
        }
        return minLen == (n + 1) ? 0 : minLen;
    }
}
// @lc code=end

