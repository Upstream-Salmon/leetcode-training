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
        boolean[] counts = new boolean[ASCII_SIZE];
        int left = 0, maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            int currIdx = s.charAt(i);
            while (counts[currIdx]) {
                counts[s.charAt(left++)] = false;
            }
            counts[currIdx] = true;
            maxLen = Math.max(maxLen, i - left + 1);
        }
        return maxLen;
    }
}
// @lc code=end

