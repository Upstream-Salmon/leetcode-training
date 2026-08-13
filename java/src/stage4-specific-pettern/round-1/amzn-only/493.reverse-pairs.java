/*
 * @lc app=leetcode id=493 lang=java
 *
 * [493] Reverse Pairs
 */

// @lc code=start
class Solution {
    public int reversePairs(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }
        int[] temp = new int[nums.length];
        return mergesort(nums, 0, nums.length - 1, temp);
    }

    private int mergesort(int[] nums, int left, int right, int[] temp) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        int count = mergesort(nums, left, mid, temp) + mergesort(nums, mid + 1, right, temp);
        int j = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (j <= right && nums[i] > 2L * nums[j]) {
                count += mid - i + 1;
                j++;
            }
        }
        int i = left;
        j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (nums[i] > nums[j]) {
                temp[k] = nums[j];
                j++;
            } else {
                temp[k] = nums[i];
                i++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k++] = nums[i++];
        }
        while (j <= right) {
            temp[k++] = nums[j++];
        }
        for (int p = left; p <= right; p++) {
            nums[p] = temp[p];
        }
        return count;
    }
}
// @lc code=end

