/*
 * @lc app=leetcode id=494 lang=java
 *
 * [494] Target Sum
 */

// @lc code=start
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums)
            sum += num;
        if ((sum + target) % 2 != 0)
            return 0;
        if (Math.abs(target) > sum)
            return 0;
        int sumP = (sum + target) / 2;
        int[] dp = new int[sumP + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int j = sumP; j >= num; j--) {
                dp[j] += dp[j - num];
            }
        }
        return dp[sumP];
    }
}
// @lc code=end

// numsのうちプラスで使うグループの和をsum(P)、マイナスで使うグループの和をsum(M)とする。
// 方程式：sum(P)+sum(M)=sum(nums),sum(P)-sum(M)=target
// これを変形して、2sum(P)=sum(nums)+target -> sum(P) = (sum(nums)+target)/2;
// dp[j]の定義： 合計してjとなる組み合わせの数 (ナップサック問題)
// 遷移式：dp[i] += dp[i-num]
