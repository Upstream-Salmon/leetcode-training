/*
 * @lc app=leetcode id=57 lang=java
 *
 * [57] Insert Interval
 */

// @lc code=start

import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> temp = new ArrayList<>();
        int i = 0;
        while (i < intervals.length && intervals[i][1] < newInterval[0]) {
            temp.add(intervals[i++]);
        }
        int[] mergedInterval = { newInterval[0], newInterval[1] };
        while (i < intervals.length && intervals[i][0] <= newInterval[1]) {
            mergedInterval[0] = Math.min(mergedInterval[0], intervals[i][0]);
            mergedInterval[1] = Math.max(mergedInterval[1], intervals[i][1]);
            i++;
        }
        temp.add(mergedInterval);
        while (i < intervals.length) {
            temp.add(intervals[i++]);
        }
        int[][] res = new int[temp.size()][];
        for (int j = 0; j < res.length; j++) {
            res[j] = temp.get(j);
        }
        return res;
    }
}
// @lc code=end
