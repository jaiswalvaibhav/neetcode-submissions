class Solution {
    int[] visited;
    Map<Integer, List<Integer>> adj;
    boolean temp;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // The gist of this question is that we need to find if any circle exists or not
        // If circle exsists, it will create interdependency on each other, leading to not being able to complete each other's pre-requisites

        // Now, in a graph, the way to find cycle is to find backedge

        adj = new HashMap<>();
        for (int[] p : prerequisites) {
            adj.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
        }


        visited = new int[numCourses]; // 0 means yet to start, 1 means in progress, 2 means done
        
        // DFS
        boolean ans=true;
        for(int key: adj.keySet()){
            temp=true;
            ans = dfs(key);
            if(!ans)
                return false;
        }

        return true;
    }

    private boolean dfs(int key){
        visited[key]=1;
        for(int edge: adj.getOrDefault(key, List.of())){
            if(visited[edge]==0){
                visited[edge]=1;
                temp = dfs(edge);
            }
            else if (visited[edge]==1){
                return false;
            }
        }
        visited[key]=2;
        return temp;
    }
}
