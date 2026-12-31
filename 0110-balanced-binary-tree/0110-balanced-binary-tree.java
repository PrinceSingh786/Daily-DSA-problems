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
    public int height(TreeNode root){
        if(root==null)return 0;
        int leftH = height(root.left) , rightH = height(root.right);
        return Math.max(leftH,rightH)+1;
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null)return true;
        int leftH = height(root.left) , rightH = height(root.right);
        return Math.abs(leftH-rightH)<=1 && isBalanced(root.left) && isBalanced(root.right);
    }
}