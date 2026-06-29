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
        int n = intervals.length, q = queries.length;
        int[][] sortedQueries = new int[q][2];
        for (int i = 0; i < q; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[q];
        int i = 0;

        for (int j = 0; j < q; j++) {
            int queryValue = sortedQueries[j][0];
            int queryIndex = sortedQueries[j][1];
            while (i < n && intervals[i][0] <= queryValue) {
                int start = intervals[i][0];
                int end = intervals[i][1];
                int length = end - start + 1;
                minHeap.offer(new int[] {length, end});
                i++;
            }
            while (!minHeap.isEmpty() && minHeap.peek()[1] < queryValue) {
                minHeap.poll();
            }
            if (!minHeap.isEmpty()) {
                result[queryIndex] = minHeap.peek()[0];
            } else {
                result[queryIndex] = -1;
            }
        }
        return result;
    }
}
// @lc code=end

