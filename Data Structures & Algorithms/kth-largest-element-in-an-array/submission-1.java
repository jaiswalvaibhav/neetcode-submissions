class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(b,a));

        // n-k, min: 3,5,4
        for(int n: nums){
            pq.add(n);
        }

        int i=1;
        while(i<k){
            pq.poll();
            i++;
        }

        return pq.poll();
    }
}
