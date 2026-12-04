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
    private int countNode(TreeNode root, int count){
        if(root==null) return count;
        int left=countNode(root.left,count+1);
        int right=countNode(root.right,count+1);
        return Math.max(left,right);
    }
    public int maxDepth(TreeNode root) {
        return countNode(root,0);
    }
}