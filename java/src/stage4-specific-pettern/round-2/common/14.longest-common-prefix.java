/*
 * @lc app=leetcode id=14 lang=java
 *
 * [14] Longest Common Prefix
 */

// @lc code=start
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        String s1 = strs[0];
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || c != strs[j].charAt(i)) {
                    return s1.substring(0, i);
                }
            }
        }
        return s1;
    }
}
// @lc code=end

