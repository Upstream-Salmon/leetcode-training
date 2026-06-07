/*
 * @lc app=leetcode id=212 lang=java
 *
 * [212] Word Search II
 */

// @lc code=start

import java.util.ArrayList;

class Solution {
    TrieNode head = new TrieNode();

    private class TrieNode {
        TrieNode[] children;
        boolean isEndOfWord;

        public TrieNode() {
            this.children = new TrieNode[26];
            this.isEndOfWord = false;
        }
    }

    private void insert(String word) {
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

    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        if (board == null || board.length == 0 || board[0].length == 0)
            return result;
        for (String word : words)
            insert(word);
        int m = board.length, n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                dfs(board, r, c, head, new StringBuilder(), visited, result);
            }
        }
        return result;
    }

    private void dfs(char[][] board, int r, int c, TrieNode curr, StringBuilder sb,
            boolean[][] visited, List<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length)
            return;
        if (visited[r][c])
            return;
        char ch = board[r][c];
        if (curr.children[ch - 'a'] == null)
            return;
        visited[r][c] = true;
        TrieNode nextNode = curr.children[ch - 'a'];
        sb.append(ch);
        if (nextNode.isEndOfWord) {
            result.add(sb.toString());
            nextNode.isEndOfWord = false;
        }
        dfs(board, r + 1, c, nextNode, sb, visited, result);
        dfs(board, r - 1, c, nextNode, sb, visited, result);
        dfs(board, r, c + 1, nextNode, sb, visited, result);
        dfs(board, r, c - 1, nextNode, sb, visited, result);
        visited[r][c] = false;
        sb.deleteCharAt(sb.length() - 1);
    }
}
// @lc code=end

