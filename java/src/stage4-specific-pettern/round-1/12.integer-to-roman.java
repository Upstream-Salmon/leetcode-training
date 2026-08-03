/*
 * @lc app=leetcode id=12 lang=java
 *
 * [12] Integer to Roman
 */

// @lc code=start
class Solution {
    public String intToRoman(int num) {
        StringBuilder sb = new StringBuilder();
        while (num - 1000 >= 0) {
            num -= 1000;
            sb.append("M");
        }
        if (num / 100 == 9) {
            num -= 900;
            sb.append("CM");
        } else if (num / 100 == 4) {
            num -= 400;
            sb.append("CD");
        } else if (num / 100 >= 5) {
            num -= 500;
            sb.append("D");
        }
        while (num - 100 >= 0) {
            num -= 100;
            sb.append("C");
        }
        if (num / 10 == 9) {
            num -= 90;
            sb.append("XC");
        } else if (num / 10 == 4) {
            num -= 40;
            sb.append("XL");
        } else if (num / 10 >= 5) {
            num -= 50;
            sb.append("L");
        }
        while (num - 10 >= 0) {
            num -= 10;
            sb.append("X");
        }
        if (num == 9) {
            num -= 9;
            sb.append("IX");
        } else if (num == 4) {
            num -= 4;
            sb.append("IV");
        } else if (num >= 5) {
            num -= 5;
            sb.append("V");
        }
        while (num - 1 >= 0) {
            num -= 1;
            sb.append("I");
        }
        return sb.toString();
    }
}
// @lc code=end

