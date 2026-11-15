/*
 * @lc app=leetcode id=1929 lang=java
 *
 * [1929] Concatenation of Array
 */

// @lc code=start
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2*n];
        for(int i = 0;i<2*n;i++){
            int read = i %n;
            ans[i] = nums[read];
        }
        return ans;
    }
}
// @lc code=end

