/*
 * @lc app=leetcode id=297 lang=java
 *
 * [297] Serialize and Deserialize Binary Tree
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode(int x) { val = x; } }
 */
public class Codec {
    private static final String DELIMITER = "#";
    private static final String NULL_STR = "X";

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeDfs(root, sb);
        return sb.toString();
    }

    private void serializeDfs(TreeNode curr, StringBuilder sb) {
        if (curr == null) {
            sb.append(NULL_STR).append(DELIMITER);
            return;
        }
        sb.append(curr.val).append(DELIMITER);
        serializeDfs(curr.left, sb);
        serializeDfs(curr.right, sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> nodes = new ArrayDeque<>(Arrays.asList(data.split(DELIMITER)));
        return deserializeDfs(nodes);
    }

    private TreeNode deserializeDfs(Queue<String> nodes) {
        String currStr = nodes.poll();
        if (currStr.equals(NULL_STR)) {
            return null;
        }
        TreeNode curr = new TreeNode(Integer.parseInt(currStr));
        curr.left = deserializeDfs(nodes);
        curr.right = deserializeDfs(nodes);
        return curr;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
// @lc code=end

