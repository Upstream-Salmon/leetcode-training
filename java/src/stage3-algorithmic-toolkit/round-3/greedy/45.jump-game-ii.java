/*
 * @lc app=leetcode id=45 lang=java
 *
 * [45] Jump Game II
 */

// @lc code=start
class Solution {
    public int jump(int[] nums) {
        if (nums == null) {
            return 0;
        }
        int reachableIdx = 0, currReachable = 0, jump = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            reachableIdx = Math.max(reachableIdx, i + nums[i]);
            if (i == currReachable) {
                jump++;
                currReachable = reachableIdx;
            }
        }
        return jump;
    }
}
// @lc code=end

