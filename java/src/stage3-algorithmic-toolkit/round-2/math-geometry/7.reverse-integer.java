/*
 * @lc app=leetcode id=7 lang=java
 *
 * [7] Reverse Integer
 */

// @lc code=start
class Solution {
    public int reverse(int x) {
        int ans = 0;
        while (x != 0) {
            int curr = x % 10;
            if (ans > Integer.MAX_VALUE / 10 || ans == Integer.MAX_VALUE / 10 && curr > 7) {
                return 0;
            }
            if (ans < Integer.MIN_VALUE / 10 || ans == Integer.MIN_VALUE / 10 && curr < -8) {
                return 0;
            }
            ans = ans * 10 + curr;
            x /= 10;
        }
        return ans;
    }
}
// @lc code=end

