/*
 * @lc app=leetcode id=230 lang=java
 *
 * [230] Kth Smallest Element in a BST
 */

// @lc code=start
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
class Solution {
    private int val;
    private int count;

    public int kthSmallest(TreeNode root, int k) {
        count = k;
        inorder(root);
        return val;
    }

    private void inorder(TreeNode node) {
        if (node == null || count <= 0)
            return;
        inorder(node.left);
        count--;
        if (count == 0) {
            val = node.val;
            return;
        }
        inorder(node.right);
    }
}
// @lc code=end
