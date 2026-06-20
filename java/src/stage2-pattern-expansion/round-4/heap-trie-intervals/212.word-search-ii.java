/*
 * @lc app=leetcode id=212 lang=java
 *
 * [212] Word Search II
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    private TrieNode root;

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private class TrieNode {
        TrieNode[] children;
        String word;

        public TrieNode() {
            this.children = new TrieNode[26];
        }
    }

    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        if (board == null || board.length == 0 || board[0].length == 0)
            return result;
        int m = board.length, n = board[0].length;
        this.root = new TrieNode();
        for (String word : words) {
            addTrie(word);
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                dfs(board, r, c, root, result);
            }
        }
        return result;
    }

    private void dfs(char[][] board, int r, int c, TrieNode curr, List<String> result) {
        int m = board.length, n = board[0].length;
        if (curr.word != null) {
            result.add(curr.word);
            curr.word = null;
        }
        if (r < 0 || r >= m || c < 0 || c >= n || board[r][c] == '#')
            return;
        char ch = board[r][c];
        int idx = ch - 'a';
        if (curr.children[idx] == null)
            return;
        board[r][c] = '#';
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0], nextC = c + DIR[1];
            dfs(board, nextR, nextC, curr.children[idx], result);
        }
        board[r][c] = ch;
    }

    private void addTrie(String word) {
        char[] chars = word.toCharArray();
        TrieNode curr = root;
        for (char c : chars) {
            int idx = c - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.word = word;
    }
}
// @lc code=end

