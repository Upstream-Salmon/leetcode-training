/*
 * @lc app=leetcode id=1899 lang=java
 *
 * [1899] Merge Triplets to Form Target Triplet
 */

// @lc code=start
class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean foundA = false, foundB = false, foundC = false;
        for (int[] t : triplets) {
            if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) {
                continue;
            }
            foundA |= t[0] == target[0];
            foundB |= t[1] == target[1];
            foundC |= t[2] == target[2];
            if (foundA && foundB && foundC) {
                return true;
            }
        }
        return foundA && foundB && foundC;
    }
}
// @lc code=end

