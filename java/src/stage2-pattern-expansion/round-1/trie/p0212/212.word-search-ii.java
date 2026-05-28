/*
 * @lc app=leetcode id=212 lang=java
 *
 * [212] Word Search II
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    private class TrieNode {
        private TrieNode[] children;
        private String word;

        public TrieNode() {
            this.children = new TrieNode[26];
            this.word = null;
        }
    }

    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        TrieNode root = buildTrie(words);
        int m = board.length;
        int n = board[0].length;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                dfs(board, r, c, root, result);
            }
        }
        return result;
    }

    private void dfs(char[][] board, int r, int c, TrieNode node, List<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] == '#')
            return;
        char ch = board[r][c];
        int idx = ch - 'a';
        if (node.children[idx] == null)
            return;
        TrieNode nextNode = node.children[idx];
        if (nextNode.word != null) {
            result.add(nextNode.word);
            nextNode.word = null;
        }
        board[r][c] = '#';
        dfs(board, r - 1, c, nextNode, result);
        dfs(board, r + 1, c, nextNode, result);
        dfs(board, r, c - 1, nextNode, result);
        dfs(board, r, c + 1, nextNode, result);
        board[r][c] = ch;
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode curr = root;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.word = word;
        }
        return root;
    }
}
// @lc code=end

