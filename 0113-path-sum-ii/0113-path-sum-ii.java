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
    public void path(List<List<Integer>> arr, TreeNode root, int targetSum, int currsum, List<Integer> lst){
        if(root == null){
            return;
        }
        currsum += root.val;
        lst.add(root.val);
        if(root.left == null && root.right == null){
            if(currsum == targetSum){
                arr.add(new ArrayList<>(lst));   
            }
            currsum -= root.val;
            lst.remove(lst.size() - 1);
            return;
        }
        path(arr, root.left, targetSum, currsum, lst);
        path(arr, root.right, targetSum, currsum, lst);
        currsum -= root.val;
        lst.remove(lst.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> arr = new ArrayList<>();
        List<Integer> lst = new ArrayList<>();
        path(arr, root, targetSum, 0, lst);
        return arr;
    }
}