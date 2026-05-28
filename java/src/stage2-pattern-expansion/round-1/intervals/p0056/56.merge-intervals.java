/*
 * @lc app=leetcode id=56 lang=java
 *
 * [56] Merge Intervals
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1)
            return intervals;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> temp = new ArrayList<>();
        int[] curr = intervals[0];
        temp.add(curr);
        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];
            int currEnd = curr[1];
            int nextStart = next[0];
            int nextEnd = next[1];
            if (currEnd >= nextStart) {
                curr[1] = Math.max(currEnd, nextEnd);
            } else {
                temp.add(next);
                curr = next;
            }
        }
        return temp.toArray(new int[temp.size()][]);
    }
}
// @lc code=end

