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
        List<List<Integer>> arr = new ArrayList<>();
        if(root == null) return arr;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int sz = q.size();
            List<Integer> nq = new ArrayList<>();

            for(int i=0; i<sz; i++){
                TreeNode out = q.remove();
                if(out.left != null){
                    q.add(out.left);
                }
                
                if(out.right != null){
                    q.add(out.right);
                }
                nq.add(out.val);
            }
            arr.add(nq);
        }
        return arr;

    }
}