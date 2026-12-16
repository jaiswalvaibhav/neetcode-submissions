class Node{
    int index, val;
    public Node(int index, int val){
        this.index=index;
        this.val=val;
    }
}
class Solution {

    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b)->Integer.compare(b.val, a.val));

        for(int i=0;i<k;i++){
            pq.add(new Node(i, nums[i]));
        }
        int[] ans = new int[nums.length-k+1];
        ans[0]= pq.peek().val;

        for(int i=k;i<nums.length;i++){
            pq.add(new Node(i, nums[i]));
            while(pq.peek().index<i-k+1){
                pq.poll();
            }
            ans[i-k+1]=pq.peek().val;
        }

        return ans;
    }
}
