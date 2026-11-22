/*
 * @lc app=leetcode id=139 lang=java
 *
 * [139] Word Break
 */

// @lc code=start

import java.util.*;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                String backWord = s.substring(j, i);
                dp[i] |= dp[j] && wordSet.contains(backWord);
            }
        }
        return dp[n];
    }
}
// @lc code=end
// dp[i]:sのi文字目までをwordDictで分割できるかどうか。
// dp[i] : dp[j]がtrueかつ、j+1文字目からi文字目までがsetに含まれる場合はtrue

// s : abc, wordDict:[ab,c],ex:true
// n:3
// dp
// 3:true
// 2:true
// 1:false
// 0:true
// i:1
// j:0 word:a
// i:2
// j:0 word:ab
// i:3
// j:0 word:abc
// j:1 word:bc
// j:2 word:c
// true