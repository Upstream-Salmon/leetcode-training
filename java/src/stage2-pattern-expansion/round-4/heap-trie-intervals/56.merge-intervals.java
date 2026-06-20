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
        List<int[]> temp = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int n = intervals.length;
        temp.add(intervals[0]);
        for (int i = 1; i < n; i++) {
            int[] latest = temp.get(temp.size() - 1);
            int[] curr = intervals[i];
            if (latest[1] >= curr[0]) {
                latest[1] = Math.max(latest[1], curr[1]);
            } else {
                temp.add(curr);
            }
        }
        return temp.toArray(new int[temp.size()][]);
    }
}
// @lc code=end

