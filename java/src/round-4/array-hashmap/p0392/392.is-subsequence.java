/*
 * @lc app=leetcode id=392 lang=java
 *
 * [392] Is Subsequence
 */

// @lc code=start
class Solution {
    public boolean isSubsequence(String s, String t) {
        if (s == null || s.length() == 0)
            return true;
        if (t == null || t.length() < s.length())
            return false;

        int left = 0;
        for (int i = 0; i < t.length(); i++) {
            if (s.charAt(left) == t.charAt(i))
                left++;
            if (left == s.length())
                break;
        }
        return left == s.length();
    }
}
// @lc code=end

