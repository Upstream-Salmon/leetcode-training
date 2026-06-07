/*
 * @lc app=leetcode id=211 lang=java
 *
 * [211] Design Add and Search Words Data Structure
 */

// @lc code=start
class WordDictionary {
    private final TrieNode head;

    private class TrieNode {
        TrieNode[] children;
        boolean isEndOfWord;

        public TrieNode() {
            this.children = new TrieNode[26];
            this.isEndOfWord = false;
        }
    }

    public WordDictionary() {
        this.head = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = head;
        char[] chars = word.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            int idx = chars[i] - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEndOfWord = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, head);
    }

    private boolean dfs(String word, int i, TrieNode curr) {
        if (curr == null)
            return false;
        if (i == word.length())
            return curr.isEndOfWord;
        if (word.charAt(i) != '.') {
            return dfs(word, i + 1, curr.children[word.charAt(i) - 'a']);
        } else {
            for (int j = 0; j < 26; j++) {
                if (curr.children[j] != null) {
                    if (dfs(word, i + 1, curr.children[j]))
                        return true;
                }
            }
            return false;
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such: WordDictionary obj = new
 * WordDictionary(); obj.addWord(word); boolean param_2 = obj.search(word);
 */
// @lc code=end

