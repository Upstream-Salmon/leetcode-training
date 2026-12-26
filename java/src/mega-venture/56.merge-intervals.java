/*
 * @lc app=leetcode id=56 lang=java
 *
 * [56] Merge Intervals
 */

// @lc code=start

import java.util.ArrayList;
import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> temp = new ArrayList<>();
        temp.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] prevInterval = temp.get(temp.size() - 1);
            int currSt = intervals[i][0];
            int currEnd = intervals[i][1];
            int prevEnd = prevInterval[1];
            if (currSt <= prevEnd) {
                prevInterval[1] = Math.max(currEnd, prevEnd);
            } else {
                temp.add(intervals[i]);
            }
        }
        int[][] res = new int[temp.size()][];
        for (int i = 0; i < res.length; i++) {
            res[i] = temp.get(i);
        }
        return res;
    }
}
// @lc code=end
