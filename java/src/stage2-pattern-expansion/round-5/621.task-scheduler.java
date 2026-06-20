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
            if (count[i] != 0) {
                pq.offer(count[i]);
            }
        }
        Queue<int[]> q = new ArrayDeque<>();
        int time = 0;
        while (!pq.isEmpty() || !q.isEmpty()) {
            while (!q.isEmpty() && q.peek()[1] <= time) {
                int[] restore = q.poll();
                pq.offer(restore[0]);
            }
            if (!pq.isEmpty()) {
                int curr = pq.poll();
                curr--;
                if (curr > 0) {
                    q.offer(new int[] {curr, time + n + 1});
                }
            }
            time++;
        }
        return time;
    }
}
// @lc code=end

