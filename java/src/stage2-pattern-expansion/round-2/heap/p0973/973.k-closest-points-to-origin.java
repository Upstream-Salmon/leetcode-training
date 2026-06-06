/*
 * @lc app=leetcode id=973 lang=java
 *
 * [973] K Closest Points to Origin
 */

// @lc code=start

import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Comparator<int[]> maxHeapOrder = (a, b) -> {
            int distanceA = a[0] * a[0] + a[1] * a[1];
            int distanceB = b[0] * b[0] + b[1] * b[1];
            return Integer.compare(distanceB, distanceA);
        };
        PriorityQueue<int[]> pq = new PriorityQueue<>(k + 1, maxHeapOrder);
        for (int[] point : points) {
            pq.offer(point);
            if (pq.size() > k)
                pq.poll();
        }
        int[][] res = new int[k][2];
        for (int i = k - 1; i >= 0; i--) {
            res[i] = pq.poll();
        }
        return res;
    }
}
// @lc code=end

