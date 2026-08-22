/*
 * @lc app=leetcode id=410 lang=java
 *
 * [410] Split Array Largest Sum
 */

// @lc code=start
class Solution {
    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        long left = 0, right = 0;
        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }
        long res = 0;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long group = 1, currSum = 0;
            for (int num : nums) {
                if (currSum + num > mid) {
                    group++;
                    currSum = 0;
                }
                currSum += num;
            }
            if (group <= k) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return (int) res;
    }
}
// @lc code=end

