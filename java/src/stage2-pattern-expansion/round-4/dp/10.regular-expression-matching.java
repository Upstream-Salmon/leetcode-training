/*
 * @lc app=leetcode id=10 lang=java
 *
 * [10] Regular Expression Matching
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public boolean isMatch(String s, String p) {
        int n1 = s.length(), n2 = p.length();
        boolean[] prev = new boolean[n2 + 1];
        boolean[] curr = new boolean[n2 + 1];
        prev[0] = true;
        for (int j = 2; j <= n2; j++) {
            prev[j] = prev[j - 2] && p.charAt(j - 1) == '*';
        }
        for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '.') {
                    curr[j] = prev[j - 1];
                } else if (p.charAt(j - 1) == '*') {
                    boolean condition1 = curr[j - 2];
                    boolean condition2 = prev[j]
                            && (s.charAt(i - 1) == p.charAt(j - 2) || p.charAt(j - 2) == '.');
                    curr[j] = condition1 || condition2;
                }
            }
            boolean[] temp = prev;
            prev = curr;
            curr = temp;
            Arrays.fill(curr, false);
        }
        return prev[n2];
    }
}
// @lc code=end

// dp[i][j]の定義：sのi文字目までが、pのj文字目までのパターンに一致する。
// 遷移式：i文字目とj文字目が一致、もしくはpのj文字目が'.'の場合
// -> dp[i][j] = dp[i-1][j-1];
// pのj文字目が'*'だった場合、
// 前の文字を使わないなら、
// -> dp[i][j] = dp[i][j-2]
// 前の文字を使うなら
// j-1文字目がi文字目と等しい、もしくは'.'の場合
// -> dp[i-1][j]
// abcとabc*
