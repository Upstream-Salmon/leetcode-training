/*
 * @lc app=leetcode id=211 lang=java
 *
 * [211] Design Add and Search Words Data Structure
 */

// @lc code=start
class WordDictionary {
    TrieNode root;

    private class TrieNode {
        TrieNode[] children;
        boolean isEndOfWord;

        public TrieNode() {
            this.children = new TrieNode[26];
            this.isEndOfWord = false;
        }
    }

    public WordDictionary() {
        this.root = new TrieNode();
    }

    public void addWord(String word) {
        char[] chars = word.toCharArray();
        TrieNode curr = root;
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
        char[] chars = word.toCharArray();
        return dfs(chars, 0, root);
    }

    private boolean dfs(char[] chars, int idx, TrieNode curr) {
        if (curr == null)
            return false;
        if (chars.length == idx)
            return curr.isEndOfWord;

        if (chars[idx] != '.') {
            int charIdx = chars[idx] - 'a';
            if (curr.children[charIdx] == null)
                return false;
            return dfs(chars, idx + 1, curr.children[charIdx]);
        } else {
            for (int j = 0; j < 26; j++) {
                if (dfs(chars, idx + 1, curr.children[j])) {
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

// idxを調べてね、の関数。currはidxの一つ親。
