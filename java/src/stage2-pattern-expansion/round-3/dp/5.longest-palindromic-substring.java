/*
 * @lc app=leetcode id=5 lang=java
 *
 * [5] Longest Palindromic Substring
 */

// @lc code=start
class Solution {
    public String longestPalindrome(String s) {
        int maxLen = 0, start = 0;
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            int len =
                    Math.max(countPalindromeLen(chars, i, i), countPalindromeLen(chars, i, i + 1));
            if (len > maxLen) {
                maxLen = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + maxLen);
    }

    private int countPalindromeLen(char[] chars, int left, int right) {
        while (left >= 0 && right < chars.length && chars[left] == chars[right]) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}
// @lc code=end

