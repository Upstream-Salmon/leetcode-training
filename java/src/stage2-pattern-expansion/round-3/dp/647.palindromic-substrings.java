/*
 * @lc app=leetcode id=647 lang=java
 *
 * [647] Palindromic Substrings
 */

// @lc code=start
class Solution {
    public int countSubstrings(String s) {
        if (s == null || s.length() == 0)
            return 0;
        char[] chars = s.toCharArray();
        int total = 0;
        for (int i = 0; i < chars.length; i++) {
            total += countPalindrome(chars, i, i);
            total += countPalindrome(chars, i, i + 1);
        }
        return total;
    }

    private int countPalindrome(char[] chars, int left, int right) {
        int count = 0;
        while (left >= 0 && right < chars.length && chars[left] == chars[right]) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
// @lc code=end

