/*
 * @lc app=leetcode id=1752 lang=java
 *
 * [1752] Check if Array Is Sorted and Rotated
 */

// @lc code=start
class Solution {
    public boolean check(int[] nums) {
        int dwnCnt = 0;
        for (int i = 0; i < nums.length; i++) {
            int j = (i + 1) % nums.length;
            if (nums[j] < nums[i]) {
                dwnCnt++;
            }
        }
        return dwnCnt <= 1;
    }
}
// @lc code=end

