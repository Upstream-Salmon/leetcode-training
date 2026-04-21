/*
 * @lc app=leetcode id=58 lang=java
 *
 * [58] Length of Last Word
 */

// @lc code=start
class Solution {
    public int lengthOfLastWord(String s) {
        if (s == null || s.length() == 0)
            return 0;

        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        int wordLen = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            i--;
            wordLen++;
        }
        return wordLen;
    }
}
// @lc code=end
