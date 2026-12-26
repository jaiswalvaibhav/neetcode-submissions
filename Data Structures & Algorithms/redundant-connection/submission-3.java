class Solution {

    int[] parent;
    int[] rank;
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
        
        // DSU approach:
        int n = edges.length;
        parent = new int[n+1];
        for(int i=1;i<=n;i++)
            parent[i]=i;
        rank = new int[n+1];

        for(int[] edge: edges){
            if(!union(edge[0], edge[1])){
                return edge;
            }
        }


        return new int[2];

    }

    private int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }

        return parent[x];
    }

    private boolean union(int u, int v){// true when new bond created; false if the parent is already same
        int a = find(u);
        int b = find(v);
        if(a==b){
            return false;
        }


        if(rank[a]==rank[b])
            rank[a]++;

        if(rank[a]<rank[b]){// make a always on top or with more rank
            int temp = a;
            a=b;
            b=temp;
        }

        // link them
        parent[b]=a;

        return true;

    } 

}
