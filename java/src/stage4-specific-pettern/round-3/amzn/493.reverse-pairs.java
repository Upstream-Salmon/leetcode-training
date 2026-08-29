/*
 * @lc app=leetcode id=493 lang=java
 *
 * [493] Reverse Pairs
 */

// @lc code=start
class Solution {
    public int reversePairs(int[] nums) {
        int[] temp = new int[nums.length];
        return mergeSort(nums, 0, nums.length - 1, temp);
    }

    private int mergeSort(int[] nums, int start, int end, int[] temp) {
        if (start >= end) {
            return 0;
        }
        int mid = start + (end - start) / 2;
        int count = mergeSort(nums, start, mid, temp) + mergeSort(nums, mid + 1, end, temp);
        int j = mid + 1;
        for (int i = start; i <= mid; i++) {
            while (j <= end && nums[i] > nums[j] * 2L) {
                count += mid - i + 1;
                j++;
            }
        }
        int i = start;
        j = mid + 1;
        int write = start;
        while (i <= mid && j <= end) {
            if (nums[i] <= nums[j]) {
                temp[write++] = nums[i++];
            } else {
                temp[write++] = nums[j++];
            }
        }
        while (i <= mid) {
            temp[write++] = nums[i++];
        }
        while (j <= end) {
            temp[write++] = nums[j++];
        }
        for (int k = start; k <= end; k++) {
            nums[k] = temp[k];
        }
        return count;
    }
}
// @lc code=end

