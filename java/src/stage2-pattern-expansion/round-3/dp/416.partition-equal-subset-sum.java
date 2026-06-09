/*
 * @lc app=leetcode id=416 lang=java
 *
 * [416] Partition Equal Subset Sum
 */

// @lc code=start
class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int num : nums)
            sum += num;
        if (sum % 2 != 0)
            return false;
        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }
        return dp[target];
    }
}
// @lc code=end

// numsを、和が等しくなるように二分割せよ
// sum(nums) = 2target -> sum(nums)/2 = target となるようなものを選べ。0-1ナップサックに帰着。
// dp[j]の定義：numsから選んで和をjとできるかどうか。
// 遷移式：dp[j] = dp[j-num]
