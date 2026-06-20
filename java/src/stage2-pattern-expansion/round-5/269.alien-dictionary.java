/*
 * @lc app=leetcode id=269 lang=java
 *
 * [269]
 */

// @lc code=start

public class Solution {
    /**
     * @param words: a list of words
     * @return: a string which is correct order
     */
    public String alienOrder(String[] words) {
        // Write your code here
        int n = words.length;
        Map<Character, Integer> inDegree = new HashMap<>();
        Map<Character, Set<Character>> adj = new HashMap<>();
        for (String word : words) {
            for (char c : word.toCharArray()) {
                if (!inDegree.containsKey(c)) {
                    inDegree.put(c, 0);
                    adj.put(c, new HashSet<>());
                }
            }
        }
        for (int i = 0; i < n - 1; i++) {
            String word1 = words[i], word2 = words[i + 1];
            int len1 = word1.length(), len2 = word2.length();
            if (len1 > len2 && word1.startsWith(word2)) {
                return "";
            }
            for (int j = 0; j < Math.min(len1, len2); j++) {
                char c1 = word1.charAt(j), c2 = word2.charAt(j);
                if (c1 != c2) {
                    if (adj.get(c1).add(c2)) {
                        inDegree.put(c2, inDegree.get(c2) + 1);
                    }
                    break;
                }
            }
        }
        Queue<Character> q = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for (char c : inDegree.keySet()) {
            if (inDegree.get(c) == 0) {
                q.offer(c);
            }
        }
        while (!q.isEmpty()) {
            char curr = q.poll();
            sb.append(curr);
            for (char next : adj.get(curr)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    q.offer(next);
                }
            }
        }
        return sb.length() == adj.size() ? sb.toString() : "";
    }
}
