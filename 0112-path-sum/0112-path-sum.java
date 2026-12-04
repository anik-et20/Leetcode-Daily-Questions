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
    public boolean findsum(TreeNode root, int targetSum, int currsum){
        if(root == null) return false;
        currsum += root.val;
        if (root.left == null && root.right == null) {
            return currsum == targetSum;
        }
        return findsum(root.left, targetSum, currsum) || findsum(root.right, targetSum, currsum);
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;
        return findsum(root, targetSum, 0);
    }
}