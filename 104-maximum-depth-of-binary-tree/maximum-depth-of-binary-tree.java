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
    public int maxDepth(TreeNode root) {
        return solve(root, 0);
    }

    public int solve(TreeNode root, int count) {
        if(root == null) {
            return count;
        }

        count++;
        int leftMax = solve(root.left, count);
        int rightMax = solve(root.right, count);

        return Math.max(leftMax, rightMax);
    }
}