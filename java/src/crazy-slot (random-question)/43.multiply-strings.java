/*
 * @lc app=leetcode id=43 lang=java
 *
 * [43] Multiply Strings
 */

// @lc code=start
class Solution {
    public String multiply(String num1, String num2) {
        if (num1 == null || num2 == null || num1.isEmpty() || num2.isEmpty()) {
            return null;
        }
        int len1 = num1.length(), len2 = num2.length();
        int[] arr = new int[len1 + len2];
        for (int i = len1 - 1; i >= 0; i--) {
            int d1 = num1.charAt(i) - '0';
            for (int j = len2 - 1; j >= 0; j--) {
                int d2 = num2.charAt(j) - '0';
                int sum = arr[i + j + 1] + d1 * d2;
                arr[i + j + 1] = sum % 10;
                arr[i + j] += sum / 10;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int val : arr) {
            if (val == 0 && sb.length() == 0) {
                continue;
            }
            sb.append(val);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}
// @lc code=end
