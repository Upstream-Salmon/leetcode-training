/*
 * @lc app=leetcode id=134 lang=java
 *
 * [134] Gas Station
 */

// @lc code=start
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sumCost = 0, sumGas = 0;
        for (int c : cost) {
            sumCost += c;
        }
        for (int g : gas) {
            sumGas += g;
        }
        if (sumCost > sumGas) {
            return -1;
        }
        int start = 0, currGas = 0;
        for (int i = 0; i < gas.length; i++) {
            int netCost = gas[i] - cost[i];
            currGas += netCost;
            if (currGas < 0) {
                start = i + 1;
                currGas = 0;
            }
        }
        return start;
    }
}
// @lc code=end

