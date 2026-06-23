/*
 * @lc app=leetcode id=134 lang=java
 *
 * [134] Gas Station
 */

// @lc code=start

import static java.lang.Math.cos;

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalSurplus = 0, currTank = 0, startIdx = 0;
        for (int i = 0; i < gas.length; i++) {
            int netGain = gas[i] - cost[i];
            totalSurplus += netGain;
            currTank += netGain;
            if (currTank < 0) {
                currTank = 0;
                startIdx = i + 1;
            }
        }
        return totalSurplus < 0 ? -1 : startIdx;
    }
}
// @lc code=end

