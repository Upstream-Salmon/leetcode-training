/*
 * @lc app=leetcode id=55 lang=java
 *
 * [55] Jump Game
 */

// @lc code=start
class Solution {
    public boolean canJump(int[] nums) {
        int farthestIdx = 0;
        for (int i = 0; i < nums.length; i++) {
            farthestIdx = Math.max(farthestIdx, i + nums[i]);
            if (i == nums.length - 1) {
                return true;
            }
            if (farthestIdx <= i) {
                return false;
            }
        }
        return true;
    }
}
// @lc code=end

// [2,0,1,0] ex:true
// farthest : 3
// i:0
// i:1
// i:2
// i:3

// [1,0,1] ex:false
// farthest:1
// i:0
// i:1