// Last updated: 27/12/2026, 12:50:43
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

    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null)
            return 0;

        height(root);
        return diameter;
    }

    // return height of tree, if binary tree space complexity O(h) else O(n)    
    public int height(TreeNode root) {
        if (root == null)
            return 0;

        int lh = height(root.left);
        int rh = height(root.right);

        diameter = Math.max(diameter, rh + lh); // we will update diamter in global var

        return 1 + Math.max(lh, rh); // we're returning height here
    }
}