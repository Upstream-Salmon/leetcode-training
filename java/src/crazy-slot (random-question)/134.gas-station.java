/*
 * @lc app=leetcode id=134 lang=java
 *
 * [134] Gas Station
 */

// @lc code=start
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalgas = 0, totalCost = 0;
        for (int i = 0; i < gas.length; i++) {
            totalgas += gas[i];
            totalCost += cost[i];
        }
        if (totalgas < totalCost) {
            return -1;
        }
        int stIdx = 0;
        int currGas = 0;
        for (int i = 0; i < gas.length; i++) {
            currGas += gas[i] - cost[i];
            if (currGas < 0) {
                stIdx = i + 1;
                currGas = 0;
            }
        }
        return stIdx;
    }
}
// @lc code=end

