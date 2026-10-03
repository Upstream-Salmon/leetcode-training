/*
 * @lc app=leetcode id=72 lang=java
 *
 * [72] Edit Distance
 */

// @lc code=start
class Solution {
    public int minDistance(String word1, String word2) {
        if (word1 == null || word2 == null) {
            return 0;
        }
        int len1 = word1.length(), len2 = word2.length();
        int[] prev = new int[len2 + 1];
        int[] curr = new int[len2 + 1];
        for (int j = 1; j <= len2; j++) {
            prev[j] = prev[j - 1] + 1;
        }
        for (int i = 1; i <= len1; i++) {
            curr[0] = prev[0] + 1;
            for (int j = 1; j <= len2; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    curr[j] = 1 + Math.min(curr[j - 1], Math.min(prev[j], prev[j - 1]));
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }
        return prev[len2];
    }
}
// @lc code=end

// dp[i][j] : the num of opetations to change substring word1 ith substring word2 jth
// dp[i][j] = min(insert, delete, replace)
// insert : dp[i][j - 1] + 1
// delete : dp[i - 1][j] + 1
// replcace : dp[i - 1][j - 1] + 1

// hors -> hor
