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

    public static TreeNode build(int[] preorder, int[] inorder, int st, int end , int n,Map<Integer,Integer> map){
        if(index >= n || st > end){
            return null;
        }
        int element = preorder[index];
        index ++;
        TreeNode root = new TreeNode(element);
        int position = map.get(element);

        root.left = build(preorder,inorder, st ,position -1,n,map);
        root.right = build(preorder,inorder, position + 1,end,n,map);
        
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        index = 0;
        int n = inorder.length;
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < inorder.length;i++){
            map.put(inorder[i] , i);
        }

        TreeNode root =  build(preorder,inorder ,0,n-1,n,map);
        return root;
    }
}