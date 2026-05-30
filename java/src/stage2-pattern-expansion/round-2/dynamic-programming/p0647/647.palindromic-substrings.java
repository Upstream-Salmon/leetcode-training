/*
 * @lc app=leetcode id=647 lang=java
 *
 * [647] Palindromic Substrings
 */

// @lc code=start
class Solution {
    public int countSubstrings(String s) {
        if (s == null || s.isEmpty())
            return 0;
        int totalCount = 0;
        for (int i = 0; i < s.length(); i++) {
            totalCount += extendAndCount(s, i, i);
            totalCount += extendAndCount(s, i, i + 1);
        }
        return totalCount;
    }

    private int extendAndCount(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
// @lc code=end

