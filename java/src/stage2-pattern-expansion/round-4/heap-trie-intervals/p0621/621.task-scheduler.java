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
        Queue<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                pq.offer(count[i]);
            }
        }
        int time = 0;
        while (!pq.isEmpty() || !q.isEmpty()) {
            while (!q.isEmpty() && q.peek()[1] <= time) {
                int[] returnTask = q.poll();
                pq.offer(returnTask[0]);
            }
            if (!pq.isEmpty()) {
                int restCount = pq.poll();
                restCount--;
                if (restCount > 0) {
                    q.offer(new int[] {restCount, time + n + 1});
                }
            }
            time++;
        }
        return time;
    }
}
// @lc code=end

// pqの中身：タスクの残り回数。
// qの中身：タスクの残り回数、復帰時間。
