/*
 * @lc app=leetcode id=269 lang=java
 *
 * [269]
 */

// @lc code=start

/**
 * @param words: a list of words
 * @return: a string which is correct order
 */
public String alienOrder(String[] words) {
    // Write your code here
    Map<Character, Set<Character>> adj = new HashMap<>();
    Map<Character, Integer> inDegree = new HashMap<>();
    for (String word : words) {
        for (char c : word.toCharArray()) {
            inDegree.put(c, 0);
            adj.putIfAbsent(c, new HashSet<>());
        }
    }
    for (int i = 0; i < words.length - 1; i++) {
        String word1 = words[i];
        String word2 = words[i + 1];
        int len1 = word1.length(), len2 = word2.length();
        boolean foundFlg = false;
        for (int j = 0; j < len1 && j < len2; j++) {
            char char1 = word1.charAt(j);
            char char2 = word2.charAt(j);
            if (char1 != char2) {
                if (!adj.get(char1).contains(char2)) {
                    adj.get(char1).add(char2);
                    inDegree.put(char2, inDegree.get(char2) + 1);
                }
                foundFlg = true;
                break;
            }
        }
        if (!foundFlg && len1 > len2) {
            return "";
        }
    }
    Queue<Character> q = new ArrayDeque<>();
    StringBuilder result = new StringBuilder();
    for (char c : inDegree.keySet()) {
        if (inDegree.get(c) == 0) {
            q.offer(c);
        }
    }
    while (!q.isEmpty()) {
        char curr = q.poll();
        result.append(curr);
        for (char next : adj.getOrDefault(curr, new HashSet<>())) {
            inDegree.put(next, inDegree.get(next) - 1);
            if (inDegree.get(next) == 0) {
                q.offer(next);
            }
        }
    }
    if (result.length() < inDegree.size()) {
        return "";
    }
    return result.toString();
}
