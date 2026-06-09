/*
 * @lc app=leetcode id=139 lang=java
 *
 * [139] Word Break
 */

// @lc code=start

import java.util.HashSet;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] = dp[j] && wordSet.contains(s.substring(j, i));
                if (dp[i])
                    break;
            }
        }
        return dp[n];
    }
}
// @lc code=end

// 遷移式：i文字目までが、wordDictにより分割可能かどうか。
// dp[i] = dp[j] && wordSet.contains(s.subString(j,i))
