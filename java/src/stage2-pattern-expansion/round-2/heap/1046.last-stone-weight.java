/*
 * @lc app=leetcode id=1046 lang=java
 *
 * [1046] Last Stone Weight
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq =
                new PriorityQueue<>(stones.length, (a, b) -> Integer.compare(b, a));
        for (int stone : stones)
            pq.offer(stone);
        while (pq.size() > 1) {
            int y = pq.poll(), x = pq.poll();
            if (y != x) {
                pq.offer(y - x);
            }
        }
        return pq.size() == 0 ? 0 : pq.poll();
    }
}
// @lc code=end

