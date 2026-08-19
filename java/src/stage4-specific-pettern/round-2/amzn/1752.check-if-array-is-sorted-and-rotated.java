/*
 * @lc app=leetcode id=1752 lang=java
 *
 * [1752] Check if Array Is Sorted and Rotated
 */

// @lc code=start
class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        int dwnCount = 0;
        for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            if (nums[i] > nums[j]) {
                dwnCount++;
            }
        }
        return dwnCount <= 1;
    }
}
// @lc code=end

