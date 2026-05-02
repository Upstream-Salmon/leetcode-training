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
        int prevIdx = -1;
        for (int i = 0; i < s.length(); i++) {
            prevIdx = t.indexOf(s.charAt(i), prevIdx + 1);
            if (prevIdx == -1)
                return false;
        }
        return true;
    }
}
// @lc code=end

