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
        Map<Integer, Integer> map = new HashMap<>();
        int[] preorderIdx = {0};
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return dfs(preorder, map, preorderIdx, 0, inorder.length - 1);
    }

    private TreeNode dfs(int[] preorder, Map<Integer, Integer> map, int[] preorderIdx, int left,
            int right) {
        if (left > right) {
            return null;
        }
        int rootVal = preorder[preorderIdx[0]++];
        TreeNode root = new TreeNode(rootVal);
        int rootIdxInInorder = map.get(rootVal);

        root.left = dfs(preorder, map, preorderIdx, left, rootIdxInInorder - 1);
        root.right = dfs(preorder, map, preorderIdx, rootIdxInInorder + 1, right);
        return root;
    }
}
// @lc code=end

