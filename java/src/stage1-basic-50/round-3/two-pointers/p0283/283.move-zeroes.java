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
        int write = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                if (i != write)
                    nums[write] = nums[i];
                write++;
            }
        }
        Arrays.fill(nums, write, nums.length, 0);
    }
}
// @lc code=end

