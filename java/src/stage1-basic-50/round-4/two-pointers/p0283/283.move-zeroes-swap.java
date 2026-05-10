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
                if (i != write) {
                    int temp = nums[write];
                    nums[write] = nums[i];
                    nums[i] = temp;
                }
                write++;
            }
        }
    }
}
// @lc code=end

