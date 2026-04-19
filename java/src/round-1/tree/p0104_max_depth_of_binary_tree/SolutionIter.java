package tree.p0104_max_depth_of_binary_tree;

import java.util.ArrayDeque;
import java.util.Queue;
import tree.TreeNode;

public class SolutionIter {
    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;
        Queue<TreeNode> queue = new ArrayDeque<>();
        int depth = 0;
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode curr = queue.poll();
                if (curr.left != null)
                    queue.add(curr.left);
                if (curr.right != null)
                    queue.add(curr.right);
            }
            depth++;
        }
        return depth;
    }
}
