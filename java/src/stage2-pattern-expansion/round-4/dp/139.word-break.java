/*
 * @lc app=leetcode id=139 lang=java
 *
 * [139] Word Break
 */

// @lc code=start

import java.util.HashSet;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        Set<String> wordSet = new HashSet<>(wordDict);
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] = dp[i] || dp[j] && wordSet.contains(s.substring(j, i));
            }
        }
        return dp[n];
    }
}
// @lc code=end

// dp[i]の定義：sのi文字目までが分割可能か
// 遷移式：dp[i] = dp[j] && substring(j,i)が辞書にある。
