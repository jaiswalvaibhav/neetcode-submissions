class Solution {
    List<List<Integer>> adj;
    boolean[] visited;
    public int countComponents(int n, int[][] edges) {
        adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int count =0;
        visited = new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                dfs(i);
            }
        }

        return count;

    }

    private void dfs(int p){
        visited[p]=true;
        for(int c:adj.get(p)){
            if(!visited[c])
                dfs(c);
        }
    }
}
