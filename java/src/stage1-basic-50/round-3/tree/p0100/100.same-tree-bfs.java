/*
 * @lc app=leetcode id=100 lang=java
 *
 * [100] Same Tree
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

/**
 * Definition for a binary tree node. public class TreeNode { int val; TreeNode left; TreeNode
 * right; TreeNode() {} TreeNode(int val) { this.val = val; } TreeNode(int val, TreeNode left,
 * TreeNode right) { this.val = val; this.left = left; this.right = right; } }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Deque<TreeNode> queue = new LinkedList<>();
        queue.offer(p);
        queue.offer(q);
        while (!queue.isEmpty()) {
            TreeNode currP = queue.poll();
            TreeNode currQ = queue.poll();
            if (currP == null && currQ == null)
                continue;
            if (currP == null || currQ == null || currP.val != currQ.val)
                return false;

            queue.offer(currP.left);
            queue.offer(currQ.left);
            queue.offer(currP.right);
            queue.offer(currQ.right);
        }
        return true;
    }
}
// @lc code=end

