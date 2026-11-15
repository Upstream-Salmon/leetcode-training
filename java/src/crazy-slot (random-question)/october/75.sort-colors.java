/*
 * @lc app=leetcode id=75 lang=java
 *
 * [75] Sort Colors
 */

// @lc code=start
class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int low = 0, mid = 0, high = n - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] nums, int left, int right) {
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }
}
// @lc code=end

// low, mid, high,


// [2,0,1,0];
// low, mid, high
// 0, 0, 3
// [0, 0, 1, 2] 0, 0, 2
// [0, 0, 1, 2] 1, 1, 2
// [0, 0, 1, 2] 2, 2, 2
// [0, 0, 1, 2] 2, 3, 2
