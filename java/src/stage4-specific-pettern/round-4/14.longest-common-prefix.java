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
        String baseStr = strs[0];
        for (int i = 0; i < baseStr.length(); i++) {
            char c = baseStr.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                String compStr = strs[j];
                if (i >= compStr.length() || c != compStr.charAt(i)) {
                    return baseStr.substring(0, i);
                }
            }
        }
        return baseStr;
    }
}
// @lc code=end

