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
        int[] value = {0};
        int[] count = {0};
        dfs(root, count, value, k);
        return value[0];
    }

    private void dfs(TreeNode curr, int[] count, int[] value, int k) {
        if (curr == null || count[0] == k)
            return;
        dfs(curr.left, count, value, k);
        count[0]++;
        if (count[0] == k) {
            value[0] = curr.val;
            return;
        }
        dfs(curr.right, count, value, k);
    }
}
// @lc code=end

