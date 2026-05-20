/*
 * @lc app=leetcode id=1046 lang=java
 *
 * [1046] Last Stone Weight
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        for (int stone : stones) {
            pq.offer(stone);
        }
        while (pq.size() > 1) {
            int y = pq.poll(), x = pq.poll();
            if (x < y) {
                pq.offer(y - x);
            }
        }
        return !pq.isEmpty() ? pq.poll() : 0;
    }
}
// @lc code=end

