/*
 * @lc app=leetcode id=973 lang=java
 *
 * [973] K Closest Points to Origin
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // 降順にする。
        Comparator<int[]> myComparator = (a, b) -> {
            int distA = a[0] * a[0] + a[1] * a[1];
            int distB = b[0] * b[0] + b[1] * b[1];
            return Integer.compare(distB, distA);
        };
        PriorityQueue<int[]> pq = new PriorityQueue<>(myComparator);
        for (int[] point : points) {
            pq.offer(point);
            if (pq.size() > k)
                pq.poll();
        }
        int[][] result = new int[k][2];
        int idx = 0;
        while (!pq.isEmpty()) {
            result[idx] = pq.poll();
            idx++;
        }
        return result;
    }
}
// @lc code=end

