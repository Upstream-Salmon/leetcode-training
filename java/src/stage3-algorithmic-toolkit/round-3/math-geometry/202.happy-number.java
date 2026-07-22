/*
 * @lc app=leetcode id=202 lang=java
 *
 * [202] Happy Number
 */

// @lc code=start
class Solution {
    public boolean isHappy(int n) {
        int slow = n, fast = n;
        do {
            slow = getNext(slow);
            fast = getNext(getNext(fast));
            if (fast == 1) {
                return true;
            }
        } while (slow != fast);
        return false;
    }

    private int getNext(int n) {
        int total = 0;
        while (n != 0) {
            total += (n % 10) * (n % 10);
            n /= 10;
        }
        return total;
    }
}
// @lc code=end

