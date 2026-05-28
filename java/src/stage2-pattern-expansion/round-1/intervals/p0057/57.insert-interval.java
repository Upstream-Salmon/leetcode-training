/*
 * @lc app=leetcode id=57 lang=java
 *
 * [57] Insert Interval
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int i = 0;
        int n = intervals.length;
        List<int[]> temp = new ArrayList<>();
        while (i < n && intervals[i][1] < newInterval[0]) {
            temp.add(intervals[i++]);
        }
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;
        }
        temp.add(newInterval);
        while (i < n) {
            temp.add(intervals[i++]);
        }
        return temp.toArray(new int[temp.size()][]);
    }
}
// @lc code=end

