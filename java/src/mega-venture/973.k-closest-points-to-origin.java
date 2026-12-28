/*
 * @lc app=leetcode id=973 lang=java
 *
 * [973] K Closest Points to Origin
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(b[1] * b[1] + b[0] * b[0], a[1] * a[1] + a[0] * a[0]));
        for (int[] p : points) {
            pq.offer(p);
            if (!pq.isEmpty() && pq.size() > k) {
                pq.poll();
            }
        }
        int[][] res = new int[k][];
        int idx = k - 1;
        while (!pq.isEmpty()) {
            res[idx--] = pq.poll();
        }
        return res;
    }
}
// @lc code=end
