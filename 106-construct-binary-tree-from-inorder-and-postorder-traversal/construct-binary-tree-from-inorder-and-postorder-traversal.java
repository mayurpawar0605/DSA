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

    public static TreeNode build(int[] inorder, int[] postorder, int st, int end, Map<Integer, Integer> map, int n) {
        if (index < 0 || st > end) {
            return null;
        }

        //create node from curr index & postorder
        int element = postorder[index];
        index --;
        TreeNode root = new TreeNode(element);

        //to track left and right subtrees from inorder sequence 
        //left 0 to position 
        //right position to n
        int position = map.get(element);

        
        root.right = build(inorder, postorder, position + 1, end, map, n);
        root.left = build(inorder, postorder, st, position - 1, map, n);

        return root;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        index = n-1;

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            //element,index -> inorder
            map.put(inorder[i], i);
        }

        int startIndex = 0;
        int endIndex = n - 1;

        return build(inorder, postorder, startIndex, endIndex, map, n);
    }
}