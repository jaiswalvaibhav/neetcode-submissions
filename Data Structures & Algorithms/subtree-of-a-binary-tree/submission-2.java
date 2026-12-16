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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return dfs(root, subRoot);
    }

    private boolean dfs(TreeNode root, TreeNode subRoot){
        if(isSame(root, subRoot))
            return true;
        boolean left=false, right=false;
        if(root.left!=null)
            left = dfs(root.left,subRoot);
        if(root.right!=null)
            right = dfs(root.right,subRoot);
        
        return (left||right);

    }

    private boolean isSame(TreeNode a, TreeNode b){
        if(a==null && b==null)
            return true;
        else if(a!=null && b!=null){
            if(a.val==b.val){
                return isSame(a.left, b.left) && isSame(a.right, b.right);
            }        
        }
        return false;
    }
}
