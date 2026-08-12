/*
 * @lc app=leetcode id=410 lang=java
 *
 * [410] Split Array Largest Sum
 */

// @lc code=start
class Solution {
    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int left = 0, right = 0;
        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }
        int splitArraySum = 0; // smaller
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int i = 0, groupCount = 0;
            while (i < n) {
                int currSum = 0;
                while (i < n && currSum + nums[i] <= mid) {
                    currSum += nums[i];
                    i++;
                }
                groupCount++;
            }
            if (groupCount <= k) {
                splitArraySum = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return splitArraySum;
    }
}
// @lc code=end

