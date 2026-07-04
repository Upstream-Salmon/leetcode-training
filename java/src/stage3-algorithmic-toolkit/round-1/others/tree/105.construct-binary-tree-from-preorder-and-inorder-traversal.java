/*
 * @lc app=leetcode id=105 lang=java
 *
 * [105] Construct Binary Tree from Preorder and Inorder Traversal
 */

// @lc code=start

import java.util.HashMap;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length == 0 || inorder.length == 0)
            return null;
        Map<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        return buildTreeHelper(0, 0, inorder.length - 1, preorder, inMap);
    }

    private TreeNode buildTreeHelper(int preStart, int inStart, int inEnd, int[] preorder,
            Map<Integer, Integer> inMap) {
        if (inStart > inEnd) {
            return null;
        }
        int rootVal = preorder[preStart];
        TreeNode root = new TreeNode(rootVal);
        int inRootIdx = inMap.get(rootVal);
        int leftTreeSize = inRootIdx - inStart;
        root.left = buildTreeHelper(preStart + 1, inStart, inRootIdx - 1, preorder, inMap);
        root.right =
                buildTreeHelper(preStart + leftTreeSize + 1, inRootIdx + 1, inEnd, preorder, inMap);
        return root;
    }
}
// @lc code=end

