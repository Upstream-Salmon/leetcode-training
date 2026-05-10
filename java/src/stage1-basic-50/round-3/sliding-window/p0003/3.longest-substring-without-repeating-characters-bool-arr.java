/*
 * @lc app=leetcode id=3 lang=java
 *
 * [3] Longest Substring Without Repeating Characters
 */

// @lc code=start
class Solution {
    private static final int ASCII_SIZE = 128;

    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty())
            return 0;
        int left = 0, maxLen = 0;
        boolean[] seen = new boolean[ASCII_SIZE];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            while (seen[c]) {
                seen[s.charAt(left++)] = false;
            }
            seen[c] = true;
            maxLen = Math.max(maxLen, i - left + 1);
        }
        return maxLen;
    }
}
// @lc code=end

