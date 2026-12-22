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
    boolean flag;
    public boolean isUnivalTree(TreeNode root) {
        flag = true;

        solve(root);

        return flag;
    }

    public void solve(TreeNode root) {
        if(root == null || flag == false) {
            return;
        }

        if(root.left != null && root.val != root.left.val) flag = false;
        if(root.right != null && root.val != root.right.val) flag = false;


        solve(root.left);
        solve(root.right);

        return;
    }
}