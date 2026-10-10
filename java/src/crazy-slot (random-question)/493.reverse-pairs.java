/*
 * @lc app=leetcode id=493 lang=java
 *
 * [493] Reverse Pairs
 */

// @lc code=start
class Solution {

    public int reversePairs(int[] nums) {
        int[] buffer = new int[nums.length];
        return mergeSort(nums, 0, nums.length - 1, buffer);
    }

    private int mergeSort(int[] nums, int left, int right, int[] buffer) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        int count = mergeSort(nums, left, mid, buffer) + mergeSort(nums, mid + 1, right, buffer);
        int j = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (j <= right && (long) nums[i] > 2L * nums[j]) {
                count += mid - i + 1;
                j++;
            }
        }
        int write = left, read1 = left, read2 = mid + 1;
        while (read1 <= mid && read2 <= right) {
            if (nums[read1] <= nums[read2]) {
                buffer[write++] = nums[read1++];
            } else {
                buffer[write++] = nums[read2++];
            }
        }
        while (read1 <= mid) {
            buffer[write++] = nums[read1++];
        }
        while (read2 <= right) {
            buffer[write++] = nums[read2++];
        }
        int k = left;
        while (k <= right) {
            nums[k] = buffer[k];
            k++;
        }
        return count;
    }
}
// @lc code=end

