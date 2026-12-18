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
    int maxDim=0;
    public int diameterOfBinaryTree(TreeNode root) {
       dim(root);
       return maxDim;

    }
    public int dim(TreeNode root){
        if(root==null)return -1;
        int left=1+dim(root.left);
        int right=1+dim(root.right);
        maxDim=Math.max(maxDim,left+right);
        return Math.max(left,right);
    }
}
