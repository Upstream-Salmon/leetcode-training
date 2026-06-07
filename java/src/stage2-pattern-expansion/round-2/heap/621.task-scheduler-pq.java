/*
 * @lc app=leetcode id=621 lang=java
 *
 * [621] Task Scheduler
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for (char task : tasks) {
            counts[task - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(26, Collections.reverseOrder());
        for (int count : counts) {
            if (count > 0)
                pq.offer(count);
        }
        Queue<int[]> queue = new ArrayDeque<>();
        int time = 0;
        while (!pq.isEmpty() || !queue.isEmpty()) {
            if (!queue.isEmpty() && queue.peek()[1] <= time)
                pq.offer(queue.poll()[0]);
            if (!pq.isEmpty()) {
                int curr = pq.poll();
                curr--;
                if (curr > 0) {
                    queue.offer(new int[] {curr, time + n + 1});
                }
            }
            time++;
        }
        return time;
    }
}
// @lc code=end

