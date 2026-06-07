/*
 * @lc app=leetcode id=56 lang=java
 *
 * [56] Merge Intervals
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> temp = new ArrayList<>();
        temp.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] last = temp.get(temp.size() - 1);
            int[] next = intervals[i];
            if (last[1] >= next[0]) {
                last[1] = Math.max(last[1], next[1]);
            } else {
                temp.add(intervals[i]);
            }
        }
        return temp.toArray(new int[temp.size()][]);
    }
}
// @lc code=end

