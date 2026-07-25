/*
 * @lc app=leetcode id=435 lang=java
 *
 * [435] Non-overlapping Intervals
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int prevEnd = Integer.MIN_VALUE, overlappingCount = 0;
        for (int[] interval : intervals) {
            int currSt = interval[0], currEnd = interval[1];
            if (prevEnd <= currSt) {
                prevEnd = currEnd;
            } else {
                overlappingCount++;
            }
        }
        return overlappingCount;
    }
}
// @lc code=end

