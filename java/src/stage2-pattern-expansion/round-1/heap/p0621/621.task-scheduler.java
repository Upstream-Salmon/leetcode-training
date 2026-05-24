/*
 * @lc app=leetcode id=621 lang=java
 *
 * [621] Task Scheduler
 */

// @lc code=start

import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        int maxFreq = 0;
        for (char c : tasks) {
            count[c - 'A']++;
            maxFreq = Math.max(maxFreq, count[c - 'A']);
        }
        int maxFreqCount = 0;
        for (int f : count) {
            if (f == maxFreq)
                maxFreqCount++;
        }
        return Math.max(tasks.length, (n + 1) * (maxFreq - 1) + maxFreqCount);
    }
}
// @lc code=end

