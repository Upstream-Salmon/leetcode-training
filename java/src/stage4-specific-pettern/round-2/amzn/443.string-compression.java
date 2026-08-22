/*
 * @lc app=leetcode id=443 lang=java
 *
 * [443] String Compression
 */

// @lc code=start
class Solution {
    public int compress(char[] chars) {
        if (chars == null || chars.length == 0) {
            return 0;
        }
        int n = chars.length, write = 0, read = 0;
        while (read < n) {
            char c = chars[read];
            int count = 0;
            while (read < n && chars[read] == c) {
                read++;
                count++;
            }
            chars[write++] = c;
            if (count > 1) {
                String repeatStr = String.valueOf(count);
                for (int i = 0; i < repeatStr.length(); i++) {
                    chars[write++] = repeatStr.charAt(i);
                }
            }
        }
        return write;
    }
}
// @lc code=end

