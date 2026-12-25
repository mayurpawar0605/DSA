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
    public static int index = 0;

    public static int findPosition(int[] inorder,int element){
        for(int i = 0; i < inorder.length;i++){
            if(inorder[i] == element){
                return i;
            }
        }
        return -1;
    }
    public static TreeNode build(int[] preorder, int[] inorder, int st, int end , int n){
        if(index >= n || st > end){
            return null;
        }
        int element = preorder[index];
        index ++;
        TreeNode root = new TreeNode(element);
        int position = findPosition(inorder,element);

        root.left = build(preorder,inorder, st ,position -1,n);
        root.right = build(preorder,inorder, position + 1,end,n);
        
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        index = 0;
        int n = inorder.length;
        TreeNode root =  build(preorder,inorder ,0,n-1,n);
        return root;
    }
}