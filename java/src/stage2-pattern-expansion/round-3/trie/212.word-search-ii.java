/*
 * @lc app=leetcode id=212 lang=java
 *
 * [212] Word Search II
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    private TrieNode root;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private class TrieNode {
        TrieNode[] children;
        String word;

        public TrieNode() {
            this.children = new TrieNode[26];
            this.word = null;
        }
    }

    public List<String> findWords(char[][] board, String[] words) {
        int m = board.length, n = board[0].length;
        this.root = new TrieNode();
        for (String word : words)
            addWord(word);
        List<String> result = new ArrayList<>();
        boolean[][] visited = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                dfs(board, r, c, root, visited, result);
            }
        }
        return result;
    }

    private void dfs(char[][] board, int r, int c, TrieNode curr, boolean[][] visited,
            List<String> result) {
        int m = board.length, n = board[0].length;
        if (r < 0 || r >= m || c < 0 || c >= n || visited[r][c])
            return;
        char ch = board[r][c];
        if (curr.children[ch - 'a'] == null)
            return;
        TrieNode nextNode = curr.children[ch - 'a'];
        if (nextNode.word != null) {
            result.add(nextNode.word);
            nextNode.word = null;
        }
        visited[r][c] = true;
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0];
            int nextC = c + DIR[1];
            dfs(board, nextR, nextC, nextNode, visited, result);
        }
        visited[r][c] = false;
    }

    private void addWord(String word) {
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

