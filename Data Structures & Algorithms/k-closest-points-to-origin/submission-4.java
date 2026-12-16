class Node{
    int x;
    int y;
    int distSquared;

    public Node(int x, int y, int distSquared){
        this.x = x;
        this.y = y;
        this.distSquared = distSquared;
    }
}

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b)->Integer.compare(b.distSquared,a.distSquared));


        for(int[] point: points){
            Node node = new Node(point[0], point[1], point[0]*point[0]+point[1]*point[1]);
            pq.add(node);
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[][] ans = new int[k][2];
        Node node;
        int i=0;
        while(!pq.isEmpty()){
            node = pq.poll();
            ans[i][0]=node.x;
            ans[i][1]=node.y;
            i++;
        }

        return ans;
    }
}
