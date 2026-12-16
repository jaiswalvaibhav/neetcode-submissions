class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a);

        for(int n: stones)
            pq.add(n);

        int first, second;
        while(pq.size()>1){
            first = pq.poll();
            second = pq.poll();

            if(first==second){
                continue;
            }
            else{
                pq.add(first-second);
            }
        }

        if(pq.size()>0)
            return pq.poll();
        
        return 0;
    }
}
