/*
 * @lc app=leetcode id=392 lang=java
 *
 * [392] Is Subsequence
 */

// @lc code=start
class Solution {
    public boolean isSubsequence(String s, String t) {
        if (s == null || t == null || s.length() > t.length()) {
            return false;
        }
        if (s.isEmpty()) {
            return true;
        }
        int sLen = s.length(), tLen = t.length();
        int sPos = 0;
        for (int i = 0; i < tLen; i++) {
            if (s.charAt(sPos) == t.charAt(i)) {
                sPos++;
            }
            if (sPos == sLen) {
                return true;
            }
        }
        return sPos == sLen;
    }
}
// @lc code=end

