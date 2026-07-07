/*
 * @lc app=leetcode id=1899 lang=java
 *
 * [1899] Merge Triplets to Form Target Triplet
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean aFound = false, bFound = false, cFound = false;
        for (int[] triplet : triplets) {
            if (triplet[0] > target[0] || triplet[1] > target[1] || triplet[2] > target[2]) {
                continue;
            }
            if (triplet[0] == target[0]) {
                aFound = true;
            }
            if (triplet[1] == target[1]) {
                bFound = true;
            }
            if (triplet[2] == target[2]) {
                cFound = true;
            }
            if (aFound && bFound && cFound) {
                return true;
            }
        }
        return aFound && bFound && cFound;
    }
}
// @lc code=end

