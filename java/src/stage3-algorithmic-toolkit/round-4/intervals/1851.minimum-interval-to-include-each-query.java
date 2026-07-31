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
        int qLen = queries.length;
        int[][] qWithIdx = new int[qLen][];
        for (int i = 0; i < qLen; i++) {
            qWithIdx[i] = new int[] {queries[i], i};
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(qWithIdx, (a, b) -> Integer.compare(a[0], b[0]));
        int[] res = new int[qLen];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int j = 0;
        for (int[] qPair : qWithIdx) {
            int qVal = qPair[0], qIdx = qPair[1];
            while (j < intervals.length && intervals[j][0] <= qVal) {
                pq.offer(new int[] {intervals[j][1] - intervals[j][0] + 1, intervals[j][1]});
                j++;
            }
            while (!pq.isEmpty() && pq.peek()[1] < qVal) {
                pq.poll();
            }
            res[qIdx] = pq.isEmpty() ? -1 : pq.peek()[0];
        }
        return res;
    }
}
// @lc code=end

