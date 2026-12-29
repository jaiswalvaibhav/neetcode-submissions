class Solution {
    public int minCostConnectPoints(int[][] points) {
        List<List<int[] >> adj = new ArrayList<>(); // node 0 -> node 1, cost where node 0 is points[0] and node 1 is points[1]
        int n = points.length; // no. of points
        for(int i=0;i<n;i++)
            adj.add(new ArrayList<>());

        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                int cost = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                adj.get(i).add(new int[]{j, cost});
                adj.get(j).add(new int[]{i, cost});
            }
        }

        boolean[] selected = new boolean[n];
        PriorityQueue<int[] > pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));// node, dist
        int[] dist = new int[n];
        for(int i=0; i<n;i++){
            dist[i]=Integer.MAX_VALUE;
        }

        // Add 0th index node's neighbors to pq
        // selected[0]=true;
        pq.offer(new int[]{0,0});
        int count=0;
        while(count<n){
            int[] poll = pq.poll();
            int node = poll[0];
            int cost = poll[1];
            if(selected[node])
                continue;
            selected[node]=true;
            count++;
            for(int[] neighbor: adj.get(node)){
                int neighborNode = neighbor[0];
                int neighborCost = neighbor[1];
                if(!selected[neighborNode]){
                    dist[neighborNode]=Math.min(neighborCost, dist[neighborNode]);
                    pq.offer(new int[]{neighborNode, neighborCost});
                }
            }
        }

        int ans=0;

        for(int i=1;i<n;i++){
            ans+=dist[i];
        }

        return ans;
        



    }
}
