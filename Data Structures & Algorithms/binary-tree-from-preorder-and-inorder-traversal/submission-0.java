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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        /* Pre-order tree: first node is the root
         Find that root in the in-order tree and then you have the size of left and right subtree: l and r
         then next to that root in the pre-order tree for l length in a similar way read the left subtree 
         and get the left and right child
         then the right subtree till length r after l
         then its left and right child
         */

        int n = inorder.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(inorder[i], i);
        }

        return solve(new TreeNode(), map, preorder, 0, n-1, inorder, 0, n-1);
        // return root;
         
    }

    private TreeNode solve( TreeNode root, HashMap<Integer, Integer> map, int[] preorder, int spre, int epre, int[] inorder, int sin, int ein){
        if(spre>epre || sin>ein)
            return null;

        root.val=preorder[spre];
        int indexRoot = map.get(root.val);
        int leftSubTreeLen = indexRoot - sin;
        int rightSubTreeLen = ein - indexRoot;

        root.left = solve(new TreeNode(), map, preorder, spre+1, spre+leftSubTreeLen, inorder, sin, indexRoot-1);
        root.right= solve(new TreeNode(), map, preorder, spre+leftSubTreeLen+1, epre, inorder, indexRoot+1, ein);

        return root;

    }
}
