/*
 * @lc app=leetcode id=767 lang=java
 *
 * [767] Reorganize String
 */

// @lc code=start

import java.util.PriorityQueue;

class Solution {
    public String reorganizeString(String s) {
        int sLen = s.length();
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
            if (count[c - 'a'] > (sLen + 1) / 2) {
                return "";
            }
        }
        var pq = new PriorityQueue<int[]>((a, b) -> Integer.compare(b[1], a[1]));
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                pq.offer(new int[] {i, count[i]});
            }
        }
        StringBuilder sb = new StringBuilder();
        while (pq.size() >= 2) {
            int[] first = pq.poll();
            char firstChar = (char) (first[0] + 'a');
            int firstCount = first[1];
            int[] second = pq.poll();
            char secondChar = (char) (second[0] + 'a');
            int secondCount = second[1];

            sb.append(firstChar).append(secondChar);

            firstCount--;
            secondCount--;

            if (firstCount > 0) {
                pq.offer(new int[] {first[0], firstCount});
            }
            if (secondCount > 0) {
                pq.offer(new int[] {second[0], secondCount});
            }
        }
        if (pq.size() == 1) {
            int[] arr = pq.poll();
            if (arr[1] >= 2) {
                return "";
            } else {
                sb.append((char) (arr[0] + 'a'));
            }
        }
        return sb.toString();
    }
}
// @lc code=end

