/*
 * @lc app=leetcode id=31 lang=java
 *
 * [31] Next Permutation
 */

// @lc code=start
class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int j = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i + 1] > nums[i]) {
                j = i;
                break;
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            if (j >= 0 && nums[j] < nums[i]) {
                swap(nums, i, j);
                break;
            }
        }
        reverse(nums, j + 1, n - 1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
        return;
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left++, right--);
        }
    }
}
// @lc code=end

// 12354 -> 12453
// 123544 -> 124345
