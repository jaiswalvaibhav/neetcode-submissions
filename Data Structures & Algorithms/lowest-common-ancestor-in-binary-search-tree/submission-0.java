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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // If both values of node p and q are < root.val, LCA lies to the right of root
        // If both values of node p and q are > root.val, LCA lies to the left of root
        // If root is in b/w node p and q, root.val is the lca

        if( p.val < root.val && q.val< root.val){
            return lowestCommonAncestor(root.left, p, q);
        }
        else if( p.val > root.val && q.val > root.val){
            return lowestCommonAncestor(root.right, p, q);
        }
        return root;
    }
}
