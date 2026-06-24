/*
 * @lc app=leetcode id=1899 lang=java
 *
 * [1899] Merge Triplets to Form Target Triplet
 */

// @lc code=start
class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean hasX = false, hasY = false, hasZ = false;
        for (int[] triplet : triplets) {
            if (triplet[0] > target[0] || triplet[1] > target[1] || triplet[2] > target[2]) {
                continue;
            }
            if (triplet[0] == target[0])
                hasX = true;
            if (triplet[1] == target[1])
                hasY = true;
            if (triplet[2] == target[2])
                hasZ = true;

            if (hasX && hasY && hasZ)
                return true;
        }
        return false;
    }
}
// @lc code=end

