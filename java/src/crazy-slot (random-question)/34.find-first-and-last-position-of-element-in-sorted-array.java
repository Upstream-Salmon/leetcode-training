/*
 * @lc app=leetcode id=34 lang=java
 *
 * [34] Find First and Last Position of Element in Sorted Array
 */

// @lc code=start
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] res = new int[2];
        res[0] = searchTargetIdx(nums, target, true);
        res[1] = searchTargetIdx(nums, target, false);
        return res;
    }

    private int searchTargetIdx(int[] nums, int target, boolean isSearchMin) {
        int n = nums.length;
        int left = 0, right = n - 1;
        int targetIdx = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                targetIdx = mid;
                if (isSearchMin) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return targetIdx;
    }
}
// @lc code=end

