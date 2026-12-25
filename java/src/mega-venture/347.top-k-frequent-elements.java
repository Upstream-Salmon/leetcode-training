/*
 * @lc app=leetcode id=347 lang=java
 *
 * [347] Top K Frequent Elements
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(count.get(b), count.get(a)));
        for (int key : count.keySet()) {
            pq.offer(key);
        }
        int[] res = new int[k];
        int idx = 0;
        while (k > 0) {
            int key = pq.poll();
            res[idx++] = key;
            k--;
        }
        return res;
    }
}
// @lc code=end
