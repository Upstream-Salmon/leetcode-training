/*
 * @lc app=leetcode id=621 lang=java
 *
 * [621] Task Scheduler
 */

// @lc code=start
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        int maxFreq = 0;
        for (char task : tasks) {
            count[task - 'A']++;
            maxFreq = Math.max(maxFreq, count[task - 'A']);
        }
        int maxFreqCount = 0;
        for (int i = 0; i < 26; i++) {
            if (count[i] == maxFreq) {
                maxFreqCount++;
            }
        }
        return Math.max(tasks.length, (n + 1) * (maxFreq - 1) + maxFreqCount);
    }
}
// @lc code=end

