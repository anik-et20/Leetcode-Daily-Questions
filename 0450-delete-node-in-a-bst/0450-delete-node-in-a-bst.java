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
    public TreeNode del(TreeNode root, int x){
        if(root == null){
            return null;
        }
        if(root.val > x){
            root.left = del(root.left, x);
        }else if(root.val < x){
            root.right = del(root.right, x);
        }else{
            //no child
            if(root.left == null && root.right == null){
                return null;
            }
            //1 child
            if(root.left == null){
                return root.right;
            }else if(root.right == null){
                return root.left;
            }
            //2 child
            TreeNode leftmin = leftsucc(root.right);
            root.val = leftmin.val;
            root.right = del(root.right, leftmin.val);
        }
        return root;
    }
    public TreeNode leftsucc(TreeNode ls){
        while(ls.left != null){
            ls = ls.left;
        }
        return ls;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        root = del(root, key);
        return root;
    }
}