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
    
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new LinkedList<>();
        Deque<TreeNode> q = new LinkedList<>();

        if (root == null) {
            return list;
        }

        //Using null sprectator

        // q.add(root);
        // q.add(null);

        // while (!q.isEmpty()) {

        //     List<Integer> temp = new ArrayList<>();
        //     TreeNode currNode = q.remove();

        //     while (currNode != null) {

        //         if (currNode.left != null) {
        //             q.add(currNode.left);
        //         }
        //         if (currNode.right != null) {
        //             q.add(currNode.right);
        //         }
        //         temp.add(currNode.val);

        //         currNode = q.remove();
        //     }

        //     list.add(temp);

        //     if (q.isEmpty()) {
        //         break;
        //     } else {
        //         q.add(null);
        //     }
        // }


        //using size
        q.add(root);

        while(!q.isEmpty()){
            List<Integer> temp = new ArrayList<>();
            int size = q.size();
            for(int i =0; i < size; i++){
                TreeNode currNode = q.remove();
                if(currNode.left != null){
                    q.add(currNode.left);
                }
                if(currNode.right != null){
                    q.add(currNode.right);
                }
                temp.add(currNode.val);
            }
            list.add(temp);
        }

        return list;
    }

}