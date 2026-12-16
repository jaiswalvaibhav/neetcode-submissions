class Solution {
    int r, c;
    public int numIslands(char[][] grid) {
        /*
        Find number of connected components by dfs on entire graph
        The no of times dfs is called is the ans
        */

        r = grid.length;
        c = grid[0].length;

        int count =0;
        for(int i=0;i<r;i++){
            for(int j=0; j<c;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(i,j, grid);
                }
            }
        }

        return count;


    }

    private void dfs(int i, int j, char[][] grid){ 
        if(i<0 || j<0 || i>=r || j>=c || grid[i][j]=='0')
            return;

        grid[i][j]='0';
        
        dfs(i-1,j, grid);//up
        dfs(i+1,j, grid);//down
        dfs(i,j+1, grid);//right
        dfs(i,j-1, grid);//left
    }
}
