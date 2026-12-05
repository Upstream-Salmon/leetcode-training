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
        int dupCount = 0, prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            int currSt = intervals[i][0];
            if (prevEnd > currSt) {
                dupCount++;
            } else {
                prevEnd = intervals[i][1];
            }
        }
        return dupCount;
    }
}
// @lc code=end

// [1,2],[2,3],[1,3] ex:1;
// dupCount:1 prevEnd:3;
// i:1 currSt:2
// i:2 currSt:1

// [1,2] ex:0;
