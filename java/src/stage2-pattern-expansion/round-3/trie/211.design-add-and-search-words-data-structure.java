/*
 * @lc app=leetcode id=211 lang=java
 *
 * [211] Design Add and Search Words Data Structure
 */

// @lc code=start
class WordDictionary {
    private TrieNode root;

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
        for (char c : chars) {
            int idx = c - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEndOfWord = true;
    }

    public boolean search(String word) {
        return dfs(word.toCharArray(), root, 0);
    }

    private boolean dfs(char[] chars, TrieNode curr, int idx) {
        if (idx == chars.length)
            return curr.isEndOfWord;
        char c = chars[idx];
        if (c != '.') {
            if (curr.children[c - 'a'] == null) {
                return false;
            }
            return dfs(chars, curr.children[c - 'a'], idx + 1);
        } else {
            for (int i = 0; i < 26; i++) {
                if (curr.children[i] != null) {
                    if (dfs(chars, curr.children[i], idx + 1)) {
                        return true;
                    }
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

// dfsの役割：自分の階層の文字があるか確認する。
