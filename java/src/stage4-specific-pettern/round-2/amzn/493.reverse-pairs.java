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
                j++;
            }
            count += (j - (mid + 1));
        }
        int left = start, right = mid + 1, write = start;
        while (left <= mid && right <= end) {
            if (nums[left] < nums[right]) {
                temp[write++] = nums[left++];
            } else {
                temp[write++] = nums[right++];
            }
        }
        while (left <= mid) {
            temp[write++] = nums[left++];
        }
        while (right <= end) {
            temp[write++] = nums[right++];
        }
        for (int i = start; i <= end; i++) {
            nums[i] = temp[i];
        }
        return count;
    }
}
// @lc code=end

