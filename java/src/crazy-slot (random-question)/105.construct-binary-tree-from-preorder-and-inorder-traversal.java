/*
 * @lc app=leetcode id=105 lang=java
 *
 * [105] Construct Binary Tree from Preorder and Inorder Traversal
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inorderMap = new HashMap<>(inorder.length);
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        int[] prePos = {0};
        return dfs(preorder, prePos, inorderMap, 0, inorder.length - 1);
    }

    private TreeNode dfs(int[] preorder, int[] prePos, Map<Integer, Integer> inorderMap, int left,
            int right) {
        if (left > right) {
            return null;
        }
        int val = preorder[prePos[0]++];
        TreeNode node = new TreeNode(val);
        int inorderPos = inorderMap.get(val);
        node.left = dfs(preorder, prePos, inorderMap, left, inorderPos - 1);
        node.right = dfs(preorder, prePos, inorderMap, inorderPos + 1, right);
        return node;
    }
}
// @lc code=end

