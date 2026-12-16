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
    public boolean isValidBST(TreeNode root) {

        return dfs(root, Integer.MAX_VALUE, Integer.MIN_VALUE);
    }

    private boolean dfs(TreeNode root, int lessThan, int greaterThan){
        if(root==null)
            return true;
        
        if(root.val<lessThan && root.val>greaterThan){
            boolean left = dfs(root.left, root.val, greaterThan);
            boolean right = dfs(root.right, lessThan, root.val);

            return  left && right;
        }
        return false;
        // boolean left = true;
        // if(root.left!=null){
        //     lessThan=root.val;
        //     if(root.left.val<lessThan && root.left.val>greaterThan)
        //         left = dfs(root.left, lessThan, greaterThan);
        //     else 
        //         left = false;
        // }

        // boolean right = true;
        // if(root.right!=null){
        //     greaterThan = root.val;
        //     if(root.right.val<lessThan && root.right.val>greaterThan)
        //         right = dfs(root.right, lessThan, greaterThan);
        //     else
        //         right = false;
        // }

        // return left && right;
    }
}
