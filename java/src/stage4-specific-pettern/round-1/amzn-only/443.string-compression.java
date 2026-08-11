/*
 * @lc app=leetcode id=443 lang=java
 *
 * [443] String Compression
 */

// @lc code=start
class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int i = 0, write = 0;
        while (i < n) {
            char c = chars[i];
            int currCount = 0;
            while (i < n && chars[i] == c) {
                i++;
                currCount++;
            }
            chars[write++] = c;
            if (currCount > 1) {
                String countStr = String.valueOf(currCount);
                for (char digitChar : countStr.toCharArray()) {
                    chars[write++] = digitChar;
                }
            }
        }
        return write;
    }
}
// @lc code=end

