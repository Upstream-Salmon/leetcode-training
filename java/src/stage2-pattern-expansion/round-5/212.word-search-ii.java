/*
 * @lc app=leetcode id=212 lang=java
 *
 * [212] Word Search II
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    TrieNode root;

    private class TrieNode {
        TrieNode[] children;
        String word;

        TrieNode() {
            this.children = new TrieNode[26];
        }
    }

    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        if (board == null || board.length == 0 || board[0].length == 0)
            return result;
        this.root = new TrieNode();
        int m = board.length, n = board[0].length;
        for (String word : words) {
            addWord(word);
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
        int charIdx = ch - 'a';
        if (curr.children[charIdx] == null) {
            return;
        }
        board[r][c] = '#';
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0], nextC = c + DIR[1];
            dfs(board, nextR, nextC, curr.children[charIdx], result);
        }
        board[r][c] = ch;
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
        curr.word = word;
    }
}
// @lc code=end

