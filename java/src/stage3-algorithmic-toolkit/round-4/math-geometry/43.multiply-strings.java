/*
 * @lc app=leetcode id=43 lang=java
 *
 * [43] Multiply Strings
 */

// @lc code=start
class Solution {
    public String multiply(String num1, String num2) {
        int len1 = num1.length(), len2 = num2.length();
        int[] pos = new int[len1 + len2];
        char[] char1 = num1.toCharArray(), char2 = num2.toCharArray();
        for (int i = len1 - 1; i >= 0; i--) {
            for (int j = len2 - 1; j >= 0; j--) {
                int curr = (char1[i] - '0') * (char2[j] - '0') + pos[i + j + 1];
                int one = curr % 10;
                int ten = curr / 10;
                pos[i + j + 1] = one;
                pos[i + j] += ten;
            }
        }
        StringBuilder sb = new StringBuilder(len1 + len2);
        for (int p : pos) {
            if (p == 0 && sb.length() == 0) {
                continue;
            }
            sb.append(p);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}
// @lc code=end

