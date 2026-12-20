package trees;

/**
 * Problem   : 814. Binary Tree Pruning
 * Link      : https://leetcode.com/problems/binary-tree-pruning/
 * Difficulty: Medium
 * Pattern   : Tree DFS — values up (postorder)
 *
 * Key idea:
 *   - Base: null → null.
 *   - Prune the children FIRST and assign back: node.left = prune(node.left), same for right.
 *   - Then: if node.val == 0 and both children are now null → return null (no 1 in this subtree).
 *   - Postorder matters: checking before pruning would keep 0s that have all-zero subtrees.
 *
 * Time : O(n). Each node visited once.
 * Space: O(h). Recursion depth = height (O(n) skewed, O(log n) balanced).
 *
 * Result: Solo
 * Date  : 20 Dec 2026
 */

public class PruneBinaryTree {
    public TreeNode pruneTree(TreeNode root) {
        if(root == null){
            return null;
        }

        root.left = pruneTree(root.left);
        root.right = pruneTree(root.right);

        if(root.left == null && root.right == null && root.val == 0){
            return null;
        }

        return root;
    }
}
