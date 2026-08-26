/*
 * @lc app=leetcode id=767 lang=java
 *
 * [767] Reorganize String
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    public String reorganizeString(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        int len = s.length();
        int[] count = new int[26];
        int maxNumOfChar = 0;
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
            maxNumOfChar = Math.max(maxNumOfChar, count[c - 'a']);
        }
        if (maxNumOfChar > (len + 1) / 2) {
            return "";
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                pq.offer(new int[] {i, count[i]});
            }
        }
        StringBuilder sb = new StringBuilder();
        while (pq.size() > 1) {
            int[] curr1 = pq.poll();
            int[] curr2 = pq.poll();
            char c1 = (char) (curr1[0] + 'a');
            char c2 = (char) (curr2[0] + 'a');
            sb.append(c1);
            sb.append(c2);
            curr1[1]--;
            curr2[1]--;
            if (curr1[1] > 0) {
                pq.offer(curr1);
            }
            if (curr2[1] > 0) {
                pq.offer(curr2);
            }
        }
        if (!pq.isEmpty()) {
            int[] curr = pq.poll();
            char c = (char) (curr[0] + 'a');
            sb.append(c);
        }
        return sb.toString();
    }
}
// @lc code=end

