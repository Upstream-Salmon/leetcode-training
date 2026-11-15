/*
 * @lc app=leetcode id=1851 lang=java
 *
 * [1851] Minimum Interval to Include Each Query
 */

// @lc code=start

import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length, qLen = queries.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[][] sortedQueries = new int[qLen][2];
        for (int i = 0; i < qLen; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));
        int[] res = new int[qLen];
        Arrays.fill(res, -1);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        int i = 0;
        for (int[] q : sortedQueries) {
            int qVal = q[0], qIdx = q[1];
            while (i < n && intervals[i][0] <= qVal) {
                int currSt = intervals[i][0];
                int currEnd = intervals[i][1];
                int currSize = currEnd - currSt + 1;
                pq.offer(new int[] {currSt, currEnd, currSize});
                i++;
            }
            while (!pq.isEmpty() && pq.peek()[1] < qVal) {
                pq.poll();
            }
            if (!pq.isEmpty())
                res[qIdx] = pq.peek()[2];
        }
        return res;
    }
}
// @lc code=end

