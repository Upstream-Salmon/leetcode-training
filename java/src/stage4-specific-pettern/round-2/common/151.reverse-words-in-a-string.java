/*
 * @lc app=leetcode id=151 lang=java
 *
 * [151] Reverse Words in a String
 */

// @lc code=start
class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }
            int j = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(s.substring(i + 1, j + 1));
        }
        return sb.toString();
    }
}
// @lc code=end

