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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> node=new ArrayList<>();
        dfs(root,0,0,node);
        node.sort((a,b)->{
            if(a[0]!=b[0]) return Integer.compare(a[0], b[0]);
            if(a[1]!=b[1]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[2],b[2]);
        });
        List<List<Integer>> res=new ArrayList<>();
        int pcol=Integer.MIN_VALUE;
        for(int[] nod: node){
            int col=nod[0], val=nod[2];
            if(col !=pcol){
                res.add(new ArrayList<>());
                pcol=col;
            }
            res.get(res.size()-1).add(val);
        }
        return res;
    }
    void dfs(TreeNode node,int r,int c,List<int[]> nodes){
        if(node==null) return;
        nodes.add(new int[]{c,r,node.val});
        dfs(node.left,r+1,c-1,nodes);
        dfs(node.right,r+1,c+1,nodes);
    }
}
