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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        int subSize=sizeMatters(subRoot,Integer.MAX_VALUE);
        Deque <TreeNode>queue=new ArrayDeque<>();
        queue.add(root);
        while(!queue.isEmpty()){
            TreeNode curr=queue.poll();
            int mainSize=sizeMatters(curr,subSize);
            if(curr.left!=null)
                queue.add(curr.left);
            if(curr.right!=null)
                queue.add(curr.right);
            if (mainSize==-1 || mainSize!=subSize) continue;
            if(isEqual(curr,subRoot)) return true;
        }
        return false;
    }
    public int sizeMatters(TreeNode root,int threshold){
        if(root==null)return 0;
        Deque<TreeNode>queue=new ArrayDeque<>();
        queue.add(root);
        int size=0;
        while(!queue.isEmpty()){
            TreeNode curr=queue.poll();
            size++;
            if(size>threshold)return -1;
            if(curr.left!=null)
                queue.add(curr.left);
            if(curr.right!=null)
                queue.add(curr.right);
        }
        return size;
    }
    public boolean isEqual(TreeNode p,TreeNode q){
        if(p!=null && q!=null){
            if(p.val!=q.val)return false;
            return isEqual(p.left,q.left) && isEqual(p.right,q.right);
        }
        else if(p==null && q==null)return true;
        else return false;
    }
}
