/*
 * @lc app=leetcode id=105 lang=java
 *
 * [105] Construct Binary Tree from Preorder and Inorder Traversal
 */

// @lc code=start

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length;
        int[] count = new int[1];
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            inorderMap.put(inorder[i], i);
        }
        return dfs(count, preorder, inorderMap, 0, n - 1);
    }

    private TreeNode dfs(int[] count, int[] preorder, Map<Integer, Integer> inorderMap, int left,
            int right) {
        if (left > right) {
            return null;
        }
        int preorderIdx = count[0];
        TreeNode curr = new TreeNode(preorder[preorderIdx]);
        count[0]++;
        int inorderIdx = inorderMap.get(preorder[preorderIdx]);
        curr.left = dfs(count, preorder, inorderMap, left, inorderIdx - 1);
        curr.right = dfs(count, preorder, inorderMap, inorderIdx + 1, right);
        return curr;
    }
}
// @lc code=end

