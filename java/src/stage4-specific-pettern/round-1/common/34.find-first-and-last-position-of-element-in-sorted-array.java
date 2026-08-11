/*
 * @lc app=leetcode id=34 lang=java
 *
 * [34] Find First and Last Position of Element in Sorted Array
 */

// @lc code=start
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] bound = {-1, -1};
        bound[0] = findBound(nums, target, true);
        bound[1] = findBound(nums, target, false);
        return bound;
    }

    private int findBound(int[] nums, int target, boolean leftBoundSearchFlg) {
        int n = nums.length, left = 0, right = n - 1;
        int bound = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                bound = mid;
                if (leftBoundSearchFlg) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return bound;
    }
}
// @lc code=end

