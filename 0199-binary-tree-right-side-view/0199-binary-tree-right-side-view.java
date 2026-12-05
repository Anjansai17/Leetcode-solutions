/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    List<Integer> result = new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return result;
    }

    void dfs(TreeNode root, int level) {

        if (root == null) {
            return;
        }

        // First node at each level
        if (level == result.size()) {
            result.add(root.val);
        }

        // Visit right first
        dfs(root.right, level + 1);

        // Then visit left
        dfs(root.left, level + 1);
    }
}
