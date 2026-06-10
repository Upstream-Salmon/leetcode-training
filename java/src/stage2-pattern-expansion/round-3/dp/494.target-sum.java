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
        if (Math.abs(target) > sum || (sum + target) % 2 != 0)
            return 0;
        int newTarget = (sum + target) / 2;
        int[] dp = new int[newTarget + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int j = newTarget; j >= num; j--) {
                dp[j] += dp[j - num];
            }
        }
        return dp[newTarget];
    }
}
// @lc code=end

// numnsの中でプラスで使うものの合計をP,マイナスで使うものの合計をMとする。
// P + M = sum(nums)
// P - M = target
// 2P = sum(nums) + target
// P = (sum(nums) + target)/2
// つまり、numsの中からいくつかを選んで、合計(sum(nums) + target)/2にする問題に帰着できる(0-1knap sack)
// dp[j]の定義：合計jになる組み合わせの数。
// 遷移式：dp[j] = dp[j-num]
