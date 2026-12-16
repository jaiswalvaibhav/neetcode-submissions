class KthLargest {
    PriorityQueue<Integer> pq;
    int max;
    public KthLargest(int k, int[] nums) {
        max=k;
        pq = new PriorityQueue<>(k);
        for(int i: nums){
            pq.add(i);
            if(pq.size()>k)
                pq.poll();
        }

    }
    
    public int add(int val) {
        pq.add(val);
        if(pq.size()>max)
            pq.poll();
        return pq.peek();
    }
}
