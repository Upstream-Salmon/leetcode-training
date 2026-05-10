/*
 * @lc app=leetcode id=283 lang=java
 *
 * [283] Move Zeroes
 */

// @lc code=start
class Solution {
    public void moveZeroes(int[] nums) {
        if (nums == null || nums.length < 2)
            return;

        int lastNonZeroIdx = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[lastNonZeroIdx];
                nums[lastNonZeroIdx] = nums[i];
                nums[i] = temp;
                lastNonZeroIdx++;
            }
        }
    }
}
// @lc code=end
