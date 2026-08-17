/*
 * @lc app=leetcode id=28 lang=java
 *
 * [28] Find the Index of the First Occurrence in a String
 */

// @lc code=start
class Solution {
    public int strStr(String haystack, String needle) {
        int hLen = haystack.length(), nLen = needle.length();
        if (hLen < nLen) {
            return -1;
        }
        for (int i = 0; i <= hLen - nLen; i++) {
            int j = 0;
            while (j < nLen) {
                if (haystack.charAt(i + j) != needle.charAt(j)) {
                    break;
                }
                j++;
            }
            if (j == nLen) {
                return i;
            }
        }
        return -1;
    }
}
// @lc code=end

