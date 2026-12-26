class Solution {

    List<List<Integer>> adj;
    Set<Integer> set;
    boolean[] visited;
    int cycleStart=-1;
    public int[] findRedundantConnection(int[][] edges) {
        // Brute force: O(n^2)
        // Add edge one by one [u,v] and then keep running DFS.
        // If dfs from u to v is already reachable then [u,v] is the edge that can be removed
        // Since, we add the edges in the given order itself, it will make sure we are removing the last edge from last

        // Optimised approach:
        /*
            1) DSU
                keep adding edges (merge) after checking is parent is same, if you find that the parent is same,i.e. you will be adding already connected nodes. Thus it is your answer.

            2) DFS/BFS
                a) DFS: After making adj list, start DFS from 1st node and keep visiting unvisited nodes and skip parents, 
                    once you get a node that is visited, i.e. you have completed the cycle and store these elemnts in a set.
                    Then, start mapping edges from last in the edges list and if both nodes of the edge lie in the set, that edge can be be removed

                b) BFS: A bit more calc to find cycle
        */
        
        // DFS approach:
        int n = edges.length;
        visited = new boolean[n+1];
        set = new HashSet<>();
        adj = new ArrayList<>();

        for(int i=0;i<=n;i++)// ignore the node at index i=0 and use from i=1 to n
            adj.add(new ArrayList<>());

        for(int[] edge: edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        // DFS
        dfs(1,0);

        for(int i=n-1; i>=0; i--){
            if(set.contains(edges[i][0]) && set.contains(edges[i][1]))
                return new int[]{edges[i][0], edges[i][1]};
        }

        return new int[2];

    }

    private boolean dfs(int c, int p){
        visited[c]=true;
        for(int node: adj.get(c)){
            if(node==p)
                continue;
            if(!visited[node]){
                if(!dfs(node, c)){
                    if(cycleStart!=-1){
                        set.add(node);
                        if(cycleStart==node)
                            cycleStart=-1;
                    }
                    return false;
                }
            }
            else{
                cycleStart=node;
                set.add(node);
                return false;
            }
        }
        return true;
    }

}
