/*
 * @lc app=leetcode id=647 lang=java
 *
 * [647] Palindromic Substrings
 */

// @lc code=start
class Solution {
    public int countSubstrings(String s) {
        int totalPalindrome = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            totalPalindrome += getPalNum(s, i, i) + getPalNum(s, i, i + 1);
        }
        return totalPalindrome;
    }

    private int getPalNum(String s, int left, int right) {
        int count = 0;
        int n = s.length();
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
// @lc code=end

