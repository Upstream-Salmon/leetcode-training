/*
 * @lc app=leetcode id=13 lang=java
 *
 * [13] Roman to Integer
 */

// @lc code=start
class Solution {
    public int romanToInt(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        int prev = 0;
        int total = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            int val = getValue(s.charAt(i));
            if (prev <= val) {
                total += val;
            } else {
                total -= val;
            }
            prev = val;
        }
        return total;
    }

    private int getValue(char c) {
        switch (c) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
        }
        return -1;
    }
}
// @lc code=end

