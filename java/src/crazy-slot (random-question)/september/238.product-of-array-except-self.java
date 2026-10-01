/*
 * @lc app=leetcode id=238 lang=java
 *
 * [238] Product of Array Except Self
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] * nums[i - 1];
        }
        int rightNum = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            ans[i] = ans[i] * rightNum;
            rightNum *= nums[i];
        }
        return ans;
    }
}
// @lc code=end

