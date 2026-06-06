/*
 * @lc app=leetcode id=621 lang=java
 *
 * [621] Task Scheduler
 */

// @lc code=start
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        int maxFreq = 0;
        for (int task : tasks) {
            counts[task - 'A']++;
            maxFreq = Math.max(maxFreq, counts[task - 'A']);
        }
        int maxFreqCount = 0;
        for (int count : counts) {
            if (count == maxFreq)
                maxFreqCount++;
        }
        return Math.max(tasks.length, (maxFreq - 1) * (n + 1) + maxFreqCount);
    }
}
// @lc code=end

