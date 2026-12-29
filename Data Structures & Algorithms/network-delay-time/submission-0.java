class Solution {

    public int networkDelayTime(int[][] times, int n, int k) {
        // We need to calc the time taken to travel from one node to all others.
        // And since the edge weight will always be positive, we can use Dijkstra's algo to find all the times from the given node
        // Then take the max of all the times for getting the min. time to reach all nodes

        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] time: times){
            int u = time[0];
            int v = time[1];
            int w = time[2];
            adj.get(u).add(new int[]{v, w});
        }

        // Now Disjkstra's algo
        // Start with an dist array which has distance from node k = Integer.MAX_VALUE or max(time)
        // Store the 1st node in a pq and then process it, update the min distance of the node to dist to 0
        // Poll it navigate thru its connected nodes one by one, and add them to pq, then process it to update the distance using node and disstance

        int[] dist = new int[n+1];
        for(int i=1;i<=n;i++){
            dist[i]=Integer.MAX_VALUE;
        }
        dist[k]=0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1])); // stores {node, dist}
        pq.offer(new int[]{k, 0});

        while(!pq.isEmpty()){
            int[] poll = pq.poll();
            int d = poll[1];
            int node = poll[0];
            if(d>dist[node])
                continue;
                
            for(int[] val: adj.get(node)){
                int childNode = val[0];
                int childDist = val[1];
                if(d+childDist<dist[childNode]){
                    dist[childNode]= d+childDist;
                    pq.offer(new int[]{childNode, d+childDist});
                }
            }
        }


        int ans = 0;
        for(int i=1;i<=n; i++){
            ans = Math.max(dist[i], ans);
        }

        return (ans==Integer.MAX_VALUE)?-1:ans;
    }
}
