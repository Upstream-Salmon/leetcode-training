/*
 * @lc app=leetcode id=55 lang=java
 *
 * [55] Jump Game
 */

// @lc code=start
class Solution {
    public boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0)
            return false;
        int reachableIdx = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > reachableIdx) {
                return false;
            }
            reachableIdx = Math.max(reachableIdx, i + nums[i]);
        }
        return true;
    }
}
// @lc code=end

