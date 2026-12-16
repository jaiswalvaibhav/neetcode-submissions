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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root==null)
            return ans;
        Queue <TreeNode> q = new LinkedList<>();
        q.offer(root);
        int count;
        TreeNode node;
        while(!q.isEmpty()){
            count = q.size();
            while(count>0){
                node = q.poll();
                if(count==1){
                    ans.add(node.val);
                }

                if(node.left!=null)
                    q.offer(node.left);
                if(node.right!=null)
                    q.offer(node.right);
                count--;
            }

        }
        return ans;
    }
}
