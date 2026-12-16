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
    boolean check = false;
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        dfs(root, subRoot);
        return check;
    }

    private boolean checkSame(TreeNode root1, TreeNode root2){
        if(root1==null && root2==null)
            return true;
        if(root1!=null && root2!=null && root1.val==root2.val){
            return (checkSame(root1.left, root2.left) && checkSame(root1.right, root2.right));
        }
        else{
            return false;
        }
    }

    private void dfs(TreeNode root, TreeNode subRoot){
        if(root==null)
            return;
        
        if(checkSame(root, subRoot)){
            check = true;
            return;
        }

        dfs(root.left, subRoot);
        dfs(root.right, subRoot);

        return;
    }
}
