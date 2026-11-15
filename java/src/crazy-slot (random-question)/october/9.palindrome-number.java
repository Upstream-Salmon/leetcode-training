/*
 * @lc app=leetcode id=9 lang=java
 *
 * [9] Palindrome Number
 */

// @lc code=start
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        if (x != 0 && x % 10 == 0) {
            return false;
        }
        int y = 0;
        while (x > y) {
            int digit = x % 10;
            x /= 10;
            y = y * 10 + digit;
        }
        return x == y / 10 || x == y;
    }
}
// @lc code=end

// x = 121 12 y 1
// 1 12
