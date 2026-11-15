/*
 * @lc app=leetcode id=1899 lang=java
 *
 * [1899] Merge Triplets to Form Target Triplet
 */

// @lc code=start
class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean aFound = false, bFound = false, cFound = false;
        for (int[] tri : triplets) {
            if (tri[0] > target[0] || tri[1] > target[1] || tri[2] > target[2]) {
                continue;
            }
            if (tri[0] == target[0]) {
                aFound = true;
            }
            if (tri[1] == target[1]) {
                bFound = true;
            }
            if (tri[2] == target[2]) {
                cFound = true;
            }
        }
        return aFound && bFound && cFound;
    }
}
// @lc code=end

