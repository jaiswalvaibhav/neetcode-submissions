class Solution {
    int[][] visited;
    int r, c;
    public int numIslands(char[][] grid) {
        /*
        Find number of connected components by dfs on entire graph
        The no of times dfs is called is the ans
        */

        r = grid.length;
        c = grid[0].length;
        visited = new int[r][c];

        int count =0;
        for(int i=0;i<r;i++){
            for(int j=0; j<c;j++){
                if(grid[i][j]=='1' && visited[i][j]==0){
                    count++;
                    dfs(i,j, grid);
                }
            }
        }

        return count;


    }

    private void dfs(int i, int j, char[][] grid){ 
        if(i<0 || j<0 || i>=r || j>=c || grid[i][j]=='0' || visited[i][j]==1)
            return;

        visited[i][j]=1;
        
        dfs(i-1,j, grid);//up
        dfs(i+1,j, grid);//down
        dfs(i,j+1, grid);//right
        dfs(i,j-1, grid);//left
    }
}
