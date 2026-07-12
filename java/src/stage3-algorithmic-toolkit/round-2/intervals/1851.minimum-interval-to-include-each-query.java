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
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[][] sortedQueries = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int[] res = new int[queries.length];
        int i = 0;
        for (int[] query : sortedQueries) {
            int qVal = query[0];
            int qIdx = query[1];

            while (i < intervals.length && intervals[i][0] <= qVal) {
                pq.offer(new int[] {intervals[i][1] - intervals[i][0] + 1, intervals[i][1]});
                i++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < qVal) {
                pq.poll();
            }

            if (pq.isEmpty()) {
                res[qIdx] = -1;
            } else {
                res[qIdx] = pq.peek()[0];
            }
        }
        return res;
    }
}
// @lc code=end

