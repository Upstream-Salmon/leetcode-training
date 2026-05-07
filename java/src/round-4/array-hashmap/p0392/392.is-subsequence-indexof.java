/*
 * @lc app=leetcode id=392 lang=java
 *
 * [392] Is Subsequence
 */

// @lc code=start
class Solution {
    public boolean isSubsequence(String s, String t) {
        if (t == null || s == null || s.length() > t.length())
            return false;
        if (s.isEmpty())
            return true;

        int fromIdx = 0;
        for (char sChar : s.toCharArray()) {
            int sIdxInT = t.indexOf(sChar, fromIdx);
            if (sIdxInT == -1) {
                return false;
            } else {
                fromIdx = sIdxInT + 1;
            }
        }
        return true;
    }
}
// @lc code=end

