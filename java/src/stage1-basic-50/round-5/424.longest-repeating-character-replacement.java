/*
 * @lc app=leetcode id=424 lang=java
 *
 * [424] Longest Repeating Character Replacement
 */

// @lc code=start
class Solution {
    public int characterReplacement(String s, int k) {
        if (s == null || s.length() == 0)
            return 0;
        int left = 0, maxFreq = 0, maxLen = 0;
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'A']++;
            maxFreq = Math.max(maxFreq, counts[s.charAt(i) - 'A']);
            if (i - left + 1 > maxFreq + k) {
                counts[s.charAt(left++) - 'A']--;
            }
            maxLen = Math.max(maxLen, i - left + 1);
        }
        return maxLen;
    }
}
// @lc code=end

