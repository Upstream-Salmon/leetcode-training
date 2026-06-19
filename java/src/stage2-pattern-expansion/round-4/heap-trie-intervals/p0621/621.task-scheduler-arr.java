/*
 * @lc app=leetcode id=621 lang=java
 *
 * [621] Task Scheduler
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char task : tasks) {
            count[task - 'A']++;
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                pq.offer(new int[] {i, count[i]});
            }
        }
        Queue<int[]> q = new ArrayDeque<>();
        int time = 0;
        while (!pq.isEmpty() || !q.isEmpty()) {
            if (q.size() > 0) {
                if (q.peek()[2] == time) {
                    int[] returnTask = q.poll();
                    pq.offer(new int[] {returnTask[0], returnTask[1]});
                }
            }
            if (pq.size() > 0) {
                int[] currTask = pq.poll();
                int restCount = currTask[1];
                restCount--;
                if (restCount > 0) {
                    q.offer(new int[] {currTask[0], restCount, time + n + 1});
                }
            }
            time++;
        }
        return time;
    }
}
// @lc code=end

// pqとqで管理。
// pqの中身：タスク(インデックス)、タスクの残り回数
// qの中身：タスク、タスクの残り回数、復帰時間
