class Solution {
    List<List<Integer>> adj;
    boolean[] visited;
    int count;
    public boolean validTree(int n, int[][] edges) {
        if(n-edges.length!=1)
            return false;

        visited = new boolean[n];
        adj= new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        count = 0;
        dfs(0);

        if(count!=n)
            return false;
        
        return true;

    }

    private void dfs(int p){
        visited[p]=true;
        count++;
        for(int c: adj.get(p)){
            if(!visited[c])
                dfs(c);
        }
    }
}
