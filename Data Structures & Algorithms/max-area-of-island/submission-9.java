class Solution {
    int r, c;
    boolean[][] visited;
    public int maxAreaOfIsland(int[][] grid) {
        /*
        Find number of connected components by dfs on entire graph
        Then get area max from each new dfs
        */

        r = grid.length;
        c = grid[0].length;
        visited = new boolean[r][c];
        int max =0;
        for(int i=0;i<r;i++){
            for(int j=0; j<c;j++){
                if(grid[i][j]==1 && !visited[i][j]){
                    max=Math.max(max, dfs(i,j, grid));
                }
            }
        }

        return max;


    }

    private int dfs(int i, int j, int[][] grid){ 
        if(i<0 || j<0 || i>=r || j>=c || grid[i][j]==0 || visited[i][j])
            return 0;

        visited[i][j]=true;;
                
        return (1+dfs(i-1,j, grid)+
        dfs(i+1,j, grid)+
        dfs(i,j+1, grid)+
        dfs(i,j-1, grid));
    }
}
