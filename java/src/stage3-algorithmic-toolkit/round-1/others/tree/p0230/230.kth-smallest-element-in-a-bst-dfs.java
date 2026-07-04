/*
 * @lc app=leetcode id=230 lang=java
 *
 * [230] Kth Smallest Element in a BST
 */

// @lc code=start
/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int[] state = new int[] {k, -1};
        dfs(root, state);
        return state[1];
    }

    private void dfs(TreeNode node, int[] state) {
        if (node == null || state[0] == 0)
            return;
        dfs(node.left, state);
        if (state[0] == 0)
            return;
        state[0]--;
        if (state[0] == 0) {
            state[1] = node.val;
            return;
        }
        dfs(node.right, state);
    }
}
// @lc code=end

