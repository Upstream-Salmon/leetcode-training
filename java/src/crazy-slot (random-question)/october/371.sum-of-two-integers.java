/*
 * @lc app=leetcode id=371 lang=java
 *
 * [371] Sum of Two Integers
 */

// @lc code=start
class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            int temp = a;
            a ^= b;
            b = (temp & b) << 1;
        }
        return a;
    }
}
// @lc code=end

// a :001
// b :101 ex 110
// temp 001, a 100, b 010;
// temp 100, a 110, b 000;
