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
        Map<Character, List<Character>> adj = new HashMap<>();
        for (String word : words) {
            for (char c : word.toCharArray()) {
                if (!adj.containsKey(c))
                    adj.put(c, new ArrayList<>());
            }
        }
        int[] inDegree = new int[26];
        for (int i = 0; i < words.length - 1; i++) {
            String word1 = words[i], word2 = words[i + 1];
            int len1 = word1.length(), len2 = word2.length();
            if (len1 > len2 && word1.startsWith(word2)) {
                return "";
            }
            for (int j = 0; j < Math.min(len1, len2); j++) {
                char c1 = word1.charAt(j), c2 = word2.charAt(j);
                if (c1 != c2) {
                    adj.get(c1).add(c2);
                    inDegree[c2 - 'a']++;
                    break;
                }
            }
        }
        Queue<Character> q = new ArrayDeque<>();
        for (char c : adj.keySet()) {
            if (inDegree[c - 'a'] == 0)
                q.offer(c);
        }
        StringBuilder sb = new StringBuilder();
        while (!q.isEmpty()) {
            char curr = q.poll();
            sb.append(curr);
            for (char next : adj.get(curr)) {
                inDegree[next - 'a']--;
                if (inDegree[next - 'a'] == 0)
                    q.offer(next);
            }
        }
        if (sb.length() < adj.size()) {
            return "";
        }
        return sb.toString();
    }
}
