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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null)
            return ans;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        
        List<Integer> subAns = new ArrayList<>();
        TreeNode node;
        int count;

        while(!q.isEmpty()){
            count = q.size();
            subAns=new ArrayList<>();
            while(count>0){
                node = q.poll();
                if(node.left!=null)
                    q.offer(node.left);
                if(node.right!=null)
                    q.offer(node.right);
                    
                subAns.add(node.val);
                count--;
            }
            ans.add(subAns);
        }

        return ans;
    }
}
