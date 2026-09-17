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
        int l = s.length();
        int[] count = new int[26];
        int maxCount = 0;
        for (int i = 0; i < l; i++) {
            char c = s.charAt(i);
            count[c - 'a']++;
            maxCount = Math.max(maxCount, count[c - 'a']);
        }
        if (maxCount > (l + 1) / 2) {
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
            int[] arr1 = pq.poll();
            int[] arr2 = pq.poll();
            int idxOdChar1 = arr1[0];
            int idxOdChar2 = arr2[0];
            sb.append((char) (idxOdChar1 + 'a')).append((char) (idxOdChar2 + 'a'));
            arr1[1]--;
            arr2[1]--;
            if (arr1[1] > 0) {
                pq.offer(arr1);
            }
            if (arr2[1] > 0) {
                pq.offer(arr2);
            }
        }
        if (pq.size() == 1) {
            int[] arr = pq.poll();
            sb.append((char) (arr[0] + 'a'));
        }
        return sb.toString();
    }
}
// @lc code=end

// arr[] -> [idxOdChar, count];
