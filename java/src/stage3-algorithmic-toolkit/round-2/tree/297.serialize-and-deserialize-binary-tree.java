/*
 * @lc app=leetcode id=297 lang=java
 *
 * [297] Serialize and Deserialize Binary Tree
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode(int x) { val = x; } }
 */
public class Codec {
    private static final String SPLITTER = ",";

    private static final String NULL_MERKER = "X";

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        dfsSerialize(root, sb);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(SPLITTER);
        Queue<String> q = new ArrayDeque<>(Arrays.asList(arr));
        return dfsDeserialize(q);
    }

    private TreeNode dfsDeserialize(Queue<String> q) {
        if (q.isEmpty()) {
            return null;
        }
        String currStr = q.poll();
        if (currStr.equals(NULL_MERKER)) {
            return null;
        }
        TreeNode curr = new TreeNode(Integer.parseInt(currStr));
        curr.left = dfsDeserialize(q);
        curr.right = dfsDeserialize(q);
        return curr;
    }

    private void dfsSerialize(TreeNode curr, StringBuilder sb) {
        if (curr == null) {
            sb.append(NULL_MERKER).append(SPLITTER);
            return;
        }
        sb.append(curr.val).append(SPLITTER);
        dfsSerialize(curr.left, sb);
        dfsSerialize(curr.right, sb);
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
// @lc code=end

