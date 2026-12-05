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

    int totalTilt = 0;

    public int findTilt(TreeNode root) {
        findSum(root);
        return totalTilt;
    }

    public int findSum(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int leftSum = findSum(root.left);
        int rightSum = findSum(root.right);

        // Calculate tilt of current node
        totalTilt += Math.abs(leftSum - rightSum);

        // Return subtree sum
        return root.val + leftSum + rightSum;
    }
}
