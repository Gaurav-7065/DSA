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
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
         int n=preorder.length;
        return  helper(preorder,0,n-1,postorder,0,n-1);
    }
    public TreeNode helper(int[]preorder,int pl,int pr,int[]postorder,int pol,int por){
        
        if(pl>pr)return null;
        
        TreeNode root=new TreeNode(preorder[pl]);
        if(pl==pr)return root;
        int j=pol;
        while(j<=por&&preorder[pl+1]!=postorder[j])j++;

        int leftSize=j-pol+1;

        root.left=helper(preorder,pl+1,pl+leftSize,postorder,pol,j);
        root.right=helper(preorder,pl+leftSize+1,pr,postorder,j+1,por-1);

        return root;

    }
}