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
    public static TreeNode BuildTree(int[] nums, int st, int ed){
        if(st > ed){
            return null;
        }
        //IMP FORMULA
        int mid = st + (ed - st) / 2;
        TreeNode root = new TreeNode(nums[mid]);

        root.left = BuildTree(nums,st,mid - 1);
        root.right = BuildTree(nums,mid+1,ed);

        return root;
        }
    public TreeNode sortedArrayToBST(int[] nums) {
        TreeNode root = BuildTree(nums,0,nums.length - 1);
        return root;
    }
}