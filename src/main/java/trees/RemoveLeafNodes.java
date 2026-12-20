package trees;

/**
 * Problem   : 1325. Delete Leaves With a Given Value
 * Link      : https://leetcode.com/problems/delete-leaves-with-a-given-value/
 * Difficulty: Medium
 * Pattern   : Tree DFS — values up (postorder)
 *
 * Key idea:
 *   - Same shape as Binary Tree Pruning, with the condition val == target.
 *   - Prune children first (assign back), then: if node is now a leaf and val == target → null.
 *   - The cascade (a parent becoming a new target leaf) is automatic, because
 *     postorder checks the parent only after its children are gone.
 *
 * Time : O(n). Space: O(h).
 * Related: 814. Binary Tree Pruning
 * Result : Solo
 * Date   : 20 Dec 2026
 */

public class RemoveLeafNodes {
    public TreeNode removeLeafNodes(TreeNode root, int target) {
        if(root == null){
            return null;
        }

        root.left = removeLeafNodes(root.left, target);
        root.right = removeLeafNodes(root.right, target);

        if(root.left == null && root.right == null && root.val == target){
            return null;
        }

        return root;
    }
}
