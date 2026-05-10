package tree.p0226_invert_binary_tree;

import java.util.LinkedList;
import java.util.Queue;

import tree.*;

public class SolutionIter {
    public TreeNode invertTree(TreeNode root) {
        if (root == null)
            return null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();

            // ここで左右をスワップする処理を書く
            TreeNode temp = curr.left;
            curr.left = curr.right;
            curr.right = temp;

            // 子ノードがいれば Queue に追加する
            if (curr.left != null)
                queue.add(curr.left);
            if (curr.right != null)
                queue.add(curr.right);
        }

        return root;
    }
}
