/*
 * @lc app=leetcode id=50 lang=java
 *
 * [50] Pow(x, n)
 */

// @lc code=start
class Solution {
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        return dfs(x, N);
    }

    private double dfs(double x, long n) {
        if (n == 0) {
            return 1;
        }
        double half = dfs(x, n / 2);
        if (n % 2 != 0) {
            return half * half * x;
        } else {
            return half * half;
        }
    }
}
// @lc code=end
