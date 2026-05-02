/*
 * @lc app=leetcode id=58 lang=java
 *
 * [58] Length of Last Word
 */

// @lc code=start
class Solution {
    public int lengthOfLastWord(String s) {
        if (s == null || s.isEmpty())
            return 0;
        int right = s.length() - 1;
        while (right >= 0 && s.charAt(right) == ' ')
            right--;
        int count = 0;
        while (right >= 0 && s.charAt(right) != ' ') {
            count++;
            right--;
        }
        return count;
    }
}
// @lc code=end

