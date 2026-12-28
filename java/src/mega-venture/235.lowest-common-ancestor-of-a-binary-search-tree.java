/*
 * @lc app=leetcode id=235 lang=java
 *
 * [235] Lowest Common Ancestor of a Binary Search Tree
 */

// @lc code=start
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }
        if (p.val > q.val) {
            return lowestCommonAncestor(root, q, p);
        }
        TreeNode curr = root;
        int pVal = p.val;
        int qVal = q.val;
        while (curr != null) {
            int currVal = curr.val;
            if (pVal <= currVal && currVal <= qVal) {
                return curr;
            } else if (pVal < currVal && qVal < currVal) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return null;
    }
}
// @lc code=end
