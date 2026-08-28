/*
 * @lc app=leetcode id=443 lang=java
 *
 * [443] String Compression
 */

// @lc code=start
class Solution {
    public int compress(char[] chars) {
        int i = 0;
        int n = chars.length, write = 0;
        while (i < n) {
            char c = chars[i];
            int repeat = 0;
            while (i < n && c == chars[i]) {
                i++;
                repeat++;
            }
            chars[write++] = c;
            if (repeat < 2) {
                continue;
            }
            int repeatSt = write;
            while (repeat > 0) {
                chars[write++] = (char) (repeat % 10 + '0');
                repeat /= 10;
            }
            reverse(chars, repeatSt, write - 1);
        }
        return write;
    }

    private void reverse(char[] chars, int left, int right) {
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
    }
}
// @lc code=end

