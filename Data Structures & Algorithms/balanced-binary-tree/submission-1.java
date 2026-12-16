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

    boolean check = true;
    public boolean isBalanced(TreeNode root) {
        if(root==null)
            return true;

        dfs(root);
        
        return check;
    }

    private int dfs(TreeNode root){
        if(root==null)
            return 0;

        int leftHeight = dfs(root.left);
        int rightHeight = dfs(root.right); 

        if(Math.abs(leftHeight-rightHeight)>1){
            check = false;
        }

        return 1+Math.max(dfs(root.left), dfs(root.right));
    }
}
