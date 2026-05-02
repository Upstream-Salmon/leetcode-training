/*
 * @lc app=leetcode id=392 lang=java
 *
 * [392] Is Subsequence
 */

// @lc code=start
class Solution {
    public boolean isSubsequence(String s, String t) {
        if (s == null || t == null || s.length() > t.length())
            return false;
        if (s.isEmpty())
            return true;
        int sIdex = 0;
        char[] tChars = t.toCharArray();
        for (char tChar : tChars) {
            if (s.charAt(sIdex) == tChar) {
                sIdex++;
            }
            if (sIdex == s.length())
                return true;
        }

        return false;
    }
}
// @lc code=end

