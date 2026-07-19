/*
 * @lc app=leetcode id=1899 lang=java
 *
 * [1899] Merge Triplets to Form Target Triplet
 */

// @lc code=start
class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        if (triplets == null || target == null) {
            return false;
        }
        boolean foundA = false;
        boolean foundB = false;
        boolean foundC = false;
        for (int[] triplet : triplets) {
            if (target[0] < triplet[0] || target[1] < triplet[1] || target[2] < triplet[2]) {
                continue;
            }
            if (triplet[0] == target[0]) {
                foundA = true;
            }
            if (triplet[1] == target[1]) {
                foundB = true;
            }
            if (triplet[2] == target[2]) {
                foundC = true;
            }
            if (foundA && foundB && foundC) {
                return true;
            }
        }
        return false;
    }
}
// @lc code=end

