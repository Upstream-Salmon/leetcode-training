/*
 * @lc app=leetcode id=1004 lang=java
 *
 * [1004] Max Consecutive Ones III
 */

// @lc code=start
class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, zeroInWin = 0, maxWin = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeroInWin++;
            }
            while (zeroInWin > k) {
                if (nums[left] == 0) {
                    zeroInWin--;
                }
                left++;
            }
            maxWin = Math.max(maxWin, right - left + 1);
        }
        return maxWin;
    }
}
// @lc code=end
