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
        if(root==null)return 0;
        Deque<TreeNode>queue=new ArrayDeque<>();
        int level=0;
        queue.add(root);
        int levelSize=queue.size();
        int height=0;
        while(!queue.isEmpty()){
            TreeNode curr=queue.poll();
            levelSize--;
            if(curr.left!=null)queue.add(curr.left);
            if(curr.right!=null)queue.add(curr.right);
            if(levelSize==0){
                height++;
                levelSize=queue.size();
            }
        }
        return height;
    }
}
