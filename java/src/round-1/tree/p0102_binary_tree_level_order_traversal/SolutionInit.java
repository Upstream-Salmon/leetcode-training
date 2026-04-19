package tree.p0102_binary_tree_level_order_traversal;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import tree.TreeNode;
import java.util.ArrayDeque;

public class SolutionInit {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null)
            return result;

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currLevelVals = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currLevelVals.add(node.val);

                if (node.left != null)
                    queue.add(node.left);
                if (node.right != null)
                    queue.add(node.right);
            }
            result.add(currLevelVals);
        }
        return result;
    }
}
