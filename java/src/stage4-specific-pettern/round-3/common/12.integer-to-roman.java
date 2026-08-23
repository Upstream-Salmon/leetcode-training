/*
 * @lc app=leetcode id=12 lang=java
 *
 * [12] Integer to Roman
 */

// @lc code=start
class Solution {
    private static final String[] ROMANS =
            {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    private static final int[] VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

    public String intToRoman(int num) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROMANS.length; i++) {
            while (num >= VALUES[i]) {
                sb.append(ROMANS[i]);
                num -= VALUES[i];
            }
        }
        return sb.toString();
    }
}
// @lc code=end

