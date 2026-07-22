/*
 * @lc app=leetcode id=43 lang=java
 *
 * [43] Multiply Strings
 */

// @lc code=start
class Solution {
    public String multiply(String num1, String num2) {
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }
        int n1 = num1.length(), n2 = num2.length();
        int[] pos = new int[n1 + n2];
        char[] char1 = num1.toCharArray(), char2 = num2.toCharArray();
        for (int i = n1 - 1; i >= 0; i--) {
            for (int j = n2 - 1; j >= 0; j--) {
                int val1 = char1[i] - '0';
                int val2 = char2[j] - '0';
                int total = val1 * val2 + pos[i + j + 1];
                int one = total % 10;
                int ten = total / 10;
                pos[i + j + 1] = one;
                pos[i + j] += ten;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n1 + n2; i++) {
            if (pos[i] == 0 && sb.length() == 0) {
                continue;
            }
            sb.append(pos[i]);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}
// @lc code=end

