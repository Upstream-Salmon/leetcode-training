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
        int[][] queriesWithIdx = new int[qLen][2];
        for (int i = 0; i < qLen; i++) {
            queriesWithIdx[i] = new int[] {queries[i], i};
        }
        Arrays.sort(queriesWithIdx, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int[] res = new int[qLen];
        Arrays.fill(res, -1);
        int i = 0;
        for (int[] q : queriesWithIdx) {
            int qVal = q[0], originalIdx = q[1];
            while (i < n && intervals[i][0] <= qVal) {
                int len = intervals[i][1] - intervals[i][0] + 1;
                int end = intervals[i][1];
                pq.offer(new int[] {len, end});
                i++;
            }
            while (!pq.isEmpty() && pq.peek()[1] < qVal) {
                pq.poll();
            }
            if (!pq.isEmpty()) {
                res[originalIdx] = pq.peek()[0];
            }
        }
        return res;
    }
}
// @lc code=end

