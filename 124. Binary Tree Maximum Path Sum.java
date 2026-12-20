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
    int ans=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        util(root);
        return ans;
    }
    int util(TreeNode root){
        if(root==null) return 0;
        int l=Math.max(util(root.left),0), r=Math.max(util(root.right),0);
        ans=Math.max(ans,root.val+l+r);
        return root.val+Math.max(l,r);
    }
}
