/*
 * @lc app=leetcode id=621 lang=java
 *
 * [621] Task Scheduler
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char task : tasks) {
            count[task - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                pq.offer(count[i]);
            }
        }
        Queue<int[]> q = new ArrayDeque<>();
        int time = 0;
        while (!pq.isEmpty() || !q.isEmpty()) {
            time++;
            while (!q.isEmpty() && q.peek()[1] <= time) {
                pq.offer(q.poll()[0]);
            }
            if (pq.isEmpty()) {
                continue;
            }
            int next = pq.poll();
            next--;
            if (next > 0) {
                q.offer(new int[] { next, time + n + 1 });
            }
        }
        return time;
    }
}
// @lc code=end
