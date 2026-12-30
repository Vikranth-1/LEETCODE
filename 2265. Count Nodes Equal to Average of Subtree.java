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
    int cnt = 0;
    private int[] util(TreeNode root) {
        if(root == null) {
            return new int[]{0, 0};
        }

        int sum = root.val;
        int count = 1;
        int[] arr1 = util(root.left);
        int[] arr2 = util(root.right);
        sum += arr1[0] + arr2[0];
        count += arr1[1] + arr2[1];
        if(sum / count == root.val) {
            cnt++;
        }
        return new int[]{sum, count};
    }
    public int averageOfSubtree(TreeNode root) {
        util(root);
        return cnt;
    }
}
