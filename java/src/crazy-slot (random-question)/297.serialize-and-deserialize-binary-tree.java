/*
 * @lc app=leetcode id=297 lang=java
 *
 * [297] Serialize and Deserialize Binary Tree
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode(int x) { val = x; } }
 */
public class Codec {
    private static final String DELIMITER = "#";
    private static final String NULL_STR = "NULL";
    private int idx = 0;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        dfsSerialize(root, sb);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] dateArr = data.split(DELIMITER);
        return dfsDeserialze(dateArr);
    }

    private void dfsSerialize(TreeNode node, StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append(DELIMITER);
        }
        if (node == null) {
            sb.append(NULL_STR);
            return;
        }
        sb.append(node.val);
        dfsSerialize(node.left, sb);
        dfsSerialize(node.right, sb);
    }

    private TreeNode dfsDeserialze(String[] dataArr) {
        if (idx == dataArr.length) {
            return null;
        }
        String currStr = dataArr[idx++];
        if (currStr.equals(NULL_STR)) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(currStr));
        node.left = dfsDeserialze(dataArr);
        node.right = dfsDeserialze(dataArr);
        return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
// @lc code=end

