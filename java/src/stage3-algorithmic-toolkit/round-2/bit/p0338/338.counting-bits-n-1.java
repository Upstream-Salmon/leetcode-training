/*
 * @lc app=leetcode id=338 lang=java
 *
 * [338] Counting Bits
 */

// @lc code=start
class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int curr = i;
            int count = 0;
            while (curr != 0) {
                curr &= curr - 1;
                count++;
            }
            ans[i] = count;
        }
        return ans;
    }
}
// @lc code=end

