/*
 * @lc app=leetcode id=127 lang=java
 *
 * [127] Word Ladder
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>(wordList);
        if (!wordList.contains(endWord))
            return 0;
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);

        set.remove(beginWord);

        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String curr = queue.poll();
                if (curr.equals(endWord))
                    return level;
                char[] chars = curr.toCharArray();
                for (int j = 0; j < chars.length; j++) {
                    char originalChar = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == originalChar)
                            continue;
                        chars[j] = c;
                        String nextWord = new String(chars);
                        if (set.contains(nextWord)) {
                            if (nextWord.equals(endWord))
                                return level + 1;
                            queue.offer(nextWord);
                            set.remove(nextWord);
                        }
                    }
                    chars[j] = originalChar;
                }
            }
            level++;
        }
        return 0;
    }
}
// @lc code=end

