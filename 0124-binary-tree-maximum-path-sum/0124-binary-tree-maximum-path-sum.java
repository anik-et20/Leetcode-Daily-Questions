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
    int maxsum = Integer.MIN_VALUE;
    public int sum(TreeNode root){
        if(root == null){
            return 0;
        }
        int lsum = Math.max(0, sum(root.left));
        int rsum = Math.max(0, sum(root.right));
        maxsum = Math.max(maxsum , lsum + rsum + root.val);
        return root.val + Math.max(lsum, rsum);
    }
    public int maxPathSum(TreeNode root) {
        int ans = sum(root);
        return maxsum;
    }
}