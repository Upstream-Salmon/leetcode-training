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
        int[] counts = new int[26];
        for (char task : tasks) {
            counts[task - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < 26; i++) {
            if (counts[i] > 0)
                pq.offer(counts[i]);
        }
        Queue<int[]> q = new ArrayDeque<>();
        int time = 0;
        while (!pq.isEmpty() || !q.isEmpty()) {
            if (!q.isEmpty() && q.peek()[1] <= time) {
                pq.offer(q.poll()[0]);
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

// pqの中身：タスクの残り回数
// qの中身：タスクの残り回数、復帰可能時間
