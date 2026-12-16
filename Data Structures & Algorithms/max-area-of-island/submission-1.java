class Solution {
    int r, c;
    public int maxAreaOfIsland(int[][] grid) {
        /*
        Find number of connected components by dfs on entire graph
        Then get area max from each new dfs
        */

        r = grid.length;
        c = grid[0].length;

        int max =0;
        for(int i=0;i<r;i++){
            for(int j=0; j<c;j++){
                if(grid[i][j]==1){
                    max=Math.max(max, dfs(i,j, grid));
                }
            }
        }

        return max;


    }

    private int dfs(int i, int j, int[][] grid){ 
        if(i<0 || j<0 || i>=r || j>=c || grid[i][j]==0)
            return 0;

        grid[i][j]=0;
                
        return (1+dfs(i-1,j, grid)+
        dfs(i+1,j, grid)+
        dfs(i,j+1, grid)+
        dfs(i,j-1, grid));
    }
}
